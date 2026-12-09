-- Insertar marcas

INSERT IGNORE INTO brands (id, name) VALUES
(1, 'Toyota'),
(2, 'Nissan'),
(3, 'Volkswagen');

-- Insertar modelos

INSERT IGNORE INTO models (id, name, brand_id) VALUES
(1, 'Corolla', 1),
(2, 'RAV4', 1),
(3, 'Versa', 2),
(4, 'Sentra', 2),
(5, 'Jetta', 3),
(6, 'Polo', 3);

-- Insertar versiones

INSERT IGNORE INTO versions (id, name, model_id) VALUES
(1, 'LE', 1),
(2, 'XLE', 1),
(3, 'Limited', 2),
(4, 'XLE', 2),
(5, 'Sense', 3),
(6, 'Advance', 3),
(7, 'Sense', 4),
(8, 'SR', 4),
(9, 'Trendline', 5),
(10, 'Sportline', 5),
(11, 'Comfortline', 6),
(12, 'Highline', 6);