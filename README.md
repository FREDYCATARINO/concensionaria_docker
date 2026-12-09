# Concesionaria
Backend original Java 17 / JDK 21, frontend React Vite y MySQL 8.0.

## Prueba local (Docker)
Desde la raíz, en Bash:

```bash
docker network create crs-test-net
docker volume create crs-mysql-data
docker run -d --name carros-database --network crs-test-net --network-alias crs-data -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=carros-data -e MYSQL_USER=carros_user -e MYSQL_PASSWORD=Carros1234 -v crs-mysql-data:/var/lib/mysql mysql:8.0
```
Espera a que MySQL esté listo (`docker logs carros-database`).

```bash
docker build -t crs-srv:v1.0 ./backend
docker run -d --name crs-services --network crs-test-net -p 8080:8080 -e DB_HOST=crs-data -e DB_USER=carros_user -e DB_PASSWORD=Carros1234 -e CORS_ORIGIN=http://localhost:3000 crs-srv:v1.0
```
Espera a que Hibernate cree las tablas (`docker logs crs-services`). Ejecuta una sola vez:

```bash
docker exec -i carros-database mysql -uroot -proot < database/data.sql
docker build -t crs-ui:v1.0 ./frontend
docker run -d --name carros-ui -p 3000:80 crs-ui:v1.0
```
Abre http://localhost:3000. Las contraseñas son ejemplos de práctica.

## AWS
Antes de construir el frontend, cambia `frontend/.env` a `VITE_API_URL=http://IP_PUBLICA:11056/car`. Para el backend cambia el mapeo a `-p 11056:8080` y CORS_ORIGIN a `http://IP_PUBLICA:3000`. Autoriza ambos puertos en el grupo de seguridad. No publiques MySQL a internet. Vite incorpora la variable durante el build.

## Desarrollo frontend
`cd frontend`, `npm install`, `npm run dev`. Para usar el puerto 5173, configura CORS_ORIGIN=http://localhost:5173 en el backend. npm install genera package-lock.json; el Dockerfile usa npm ci cuando existe.

No se verificó la ejecución integral: el entorno de preparación no dispone de Docker ni acceso al registro npm.
