INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo)
VALUES ('La Ballabona', 'Antas', 4.10, 'VINEDO');

INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo)
VALUES ('Los LLanos', 'Cuevas del Almanzora', 12.50, 'OLIVAR');

INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo)
VALUES ('Cortijo Alto', 'Huércal-Overa', 8.75, 'ALMENDRO');

INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo)
VALUES ('El Saltador', 'Pulpí', 3.20, 'LECHUGAS');

INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo)
VALUES ('Vega del Antas', 'Vera', 5.00, 'CITRICOS');

INSERT INTO parcela (nombre, ubicacion, superficie, tipo_cultivo)
VALUES ('Loma de Zurgena', 'Zurgena', 15.30, 'PISTACHO');

INSERT INTO sensores (codigo, tipo_sensor, fecha_instalacion, parcela_id, name, model)
VALUES ('HS-01', 'HUMEDAD', '2026-09-15', 1, 'Sensor humedad 1', 'HS-100');

INSERT INTO sensores (codigo, tipo_sensor, fecha_instalacion, parcela_id, name, model)
VALUES ('TA-01', 'TEMPERATURA', '2026-09-15', 1, 'Sensor temperatura 1', 'TA-100');

INSERT INTO sensores (codigo, tipo_sensor, fecha_instalacion, parcela_id, name, model)
VALUES ('HS-02', 'HUMEDAD', '2026-09-20', 3, 'Sensor humedad 2', 'HS-200');

INSERT INTO sensores (codigo, tipo_sensor, fecha_instalacion, parcela_id, name, model)
VALUES ('CE-01', 'CONDUCTIVIDAD', '2026-09-20', 3, 'Sensor conductividad 1', 'CE-100');

INSERT INTO producciones (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('ACEITUNA', 18500.0, '2025-11-18', 'EXTRA', 2);

INSERT INTO producciones (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('ACEITUNA', 9200.0, '2025-12-05', 'PRIMERA', 2);

INSERT INTO producciones (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('NARANJA', 12400.0, '2026-01-22', 'PRIMERA', 5);

INSERT INTO producciones (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('LIMON', 6300.0, '2026-02-10', 'SEGUNDA', 5);

INSERT INTO producciones (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('TOMATE', 4100.0, '2026-04-03', 'EXTRA', 4);

INSERT INTO producciones (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('PIMIENTO', 3650.0, '2026-05-14', 'PRIMERA', 4);

INSERT INTO producciones (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('ALMENDRA', 2850.0, '2026-08-27', 'EXTRA', 3);

INSERT INTO producciones (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('UVA', 7800.0, '2026-09-08', 'PRIMERA', 1);

INSERT INTO producciones (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('PISTACHO', 1950.0, '2026-09-21', 'EXTRA', 6);

INSERT INTO producciones (producto, cantidad_kg, fecha_recoleccion, calidad, parcela_id)
VALUES ('ALMENDRA', 1400.0, '2026-09-30', 'SEGUNDA', 3);