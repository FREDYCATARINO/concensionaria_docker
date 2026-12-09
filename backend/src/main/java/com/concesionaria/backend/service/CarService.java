package com.concesionaria.backend.service;

import com.concesionaria.backend.dto.CarRequest;
import com.concesionaria.backend.dto.CarResponse;
import com.concesionaria.backend.entity.Car;
import com.concesionaria.backend.entity.Version;
import com.concesionaria.backend.repository.CarRepository;
import com.concesionaria.backend.repository.VersionRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CarService {

    private final CarRepository carRepository;
    private final VersionRepository versionRepository;

    // Convertir entidad a DTO
    private CarResponse toResponse(Car car) {

        return new CarResponse(
                car.getId(),
                car.getInventoryNumber(),
                car.getIncremental(),

                car.getVersion().getModel().getBrand().getName(),
                car.getVersion().getModel().getName(),
                car.getVersion().getName(),

                car.getVersion().getId(),
                car.getYear(),
                car.getType()
        );
    }

    // Consultar todos los carros
    public List<CarResponse> findAll() {

        return carRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Consultar carro por ID
    public CarResponse findById(Long id) {

        Car car = carRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Carro no encontrado"
                        )
                );

        return toResponse(car);
    }

    // Validar los datos recibidos
    private void validate(CarRequest request) {

        List<String> types = List.of(
                "Sedán",
                "SUV",
                "Hatchback",
                "Pickup",
                "Coupé"
        );

        if (request.getType() == null ||
                !types.contains(request.getType())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Tipo de vehículo inválido"
            );
        }

        if (request.getYear() == null ||
                request.getVersionId() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Año y versión son obligatorios"
            );
        }
    }

    // Registrar un carro
    public CarResponse save(CarRequest request) {

        validate(request);

        Version version = versionRepository
                .findById(request.getVersionId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Versión no encontrada"
                        )
                );

        Car car = new Car();

        car.setVersion(version);
        car.setYear(request.getYear());
        car.setType(request.getType());

        car = carRepository.saveAndFlush(car);

        car.setIncremental(car.getId());

        car.setInventoryNumber(
                String.format("MVL_%04d", car.getIncremental())
        );

        return toResponse(carRepository.save(car));
    }

    // Modificar un carro
    public CarResponse update(CarRequest request) {

        validate(request);

        if (request.getId() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El ID es obligatorio"
            );
        }

        Car car = carRepository.findById(request.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Carro no encontrado"
                        )
                );

        Version version = versionRepository
                .findById(request.getVersionId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Versión no encontrada"
                        )
                );

        car.setVersion(version);
        car.setYear(request.getYear());
        car.setType(request.getType());

        return toResponse(carRepository.save(car));
    }

    // Eliminar un carro
    public void delete(Long id) {

        Car car = carRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Carro no encontrado"
                        )
                );

        carRepository.delete(car);
    }
}