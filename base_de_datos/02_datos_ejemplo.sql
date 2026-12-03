-- Datos de prueba para una base recien creada con 01_estructura.sql.
-- Cuentas locales: demo.sops@example.com y otra.sops@example.com
-- Clave de prueba de ambas: Sops2026!
-- Esta informacion es solo para probar el proyecto; no contiene cuentas personales.
PRAGMA foreign_keys = ON;
BEGIN TRANSACTION;
INSERT INTO usuarios (id, nombre, correo, contrasenaHash, fechaRegistro) VALUES (1001, 'Génesis de prueba', 'demo.sops@example.com', 'PBKDF2WithHmacSHA256$600000$U29wcy1kZW1vLTAwMTIzNDU=$vh4NpM0Mu1lqBarLN/KSeKPKZDyzaJnfonV40mP157M=', '2026-12-03');
INSERT INTO usuarios (id, nombre, correo, contrasenaHash, fechaRegistro) VALUES (1002, 'Segunda cuenta', 'otra.sops@example.com', 'PBKDF2WithHmacSHA256$600000$U29wcy1kZW1vLTAwNjc4OTA=$2WEwIDsceKXnmjodWjrnVNpxeAE3fDvRH/c4L8o0mlI=', '2026-12-03');
INSERT INTO mascotas (id, usuarioId, nombre, tipo, raza, edad, sexo, esterilizado, fechaNacimiento, peso, fotoUri) VALUES (2001, 1001, 'Lila', 'Perro', 'cocker spaniel', '3 años', 'Hembra', 1, '03/12/2023', '12.4', NULL);
INSERT INTO mascotas (id, usuarioId, nombre, tipo, raza, edad, sexo, esterilizado, fechaNacimiento, peso, fotoUri) VALUES (2002, 1001, 'Mora', 'Gato', 'común europeo', '2 años', 'Hembra', 1, '10/09/2024', '4.2', NULL);
INSERT INTO mascotas (id, usuarioId, nombre, tipo, raza, edad, sexo, esterilizado, fechaNacimiento, peso, fotoUri) VALUES (2003, 1002, 'Tinto', 'Perro', 'mestizo', '4 años', 'Macho', 1, '18/05/2022', '18.1', NULL);
INSERT INTO salud (mascotaId, alergias, enfermedades, antecedentes, observaciones) VALUES (2001, 'Sensibilidad al polvo', 'Sin enfermedades registradas', 'Esterilización en 2024', 'Control de piel durante las revisiones');
INSERT INTO vacunas (id, mascotaId, nombre, dosis, fecha, proximaFecha, aplicada, veterinario, observaciones, recordatorio) VALUES (3001, 2001, 'Antirrábica', 1, '22/08/2026', '22/08/2027', 1, 'Clínica Huellitas', 'Registro de vacunación anual', 0);
INSERT INTO visitas_veterinarias (id, mascotaId, fecha, motivo, diagnostico, tratamiento, veterinario, clinica, peso, proximaRevision, observaciones) VALUES (4001, 2001, '20/11/2026', 'Revisión general', 'Control de rutina', 'Continuar los cuidados indicados en consulta', 'Dra. Valeria Rojas', 'Clínica Huellitas', '12.4', '20/05/2027', 'Revisar el carnet en la próxima visita');
INSERT INTO medicamentos (id, mascotaId, visitaId, nombre, dosis, intervaloHoras, fechaInicio, fechaFin, indicaciones, activo) VALUES (5001, 2001, 4001, 'Suplemento indicado en consulta', 'Según receta veterinaria', 24, '20/11/2026', '20/12/2026', 'Consultar la receta de la visita', 1);
INSERT INTO alimentacion (id, mascotaId, nombreAlimento, tipoAlimento, cantidad, unidad, vecesAlDia, horarios, fechaInicio, fechaFin, observaciones, activo) VALUES (6001, 2001, 'Alimento para perro adulto', 'Seco', '180', 'g', 2, '08:00 y 18:00', '2026-11-20', '', 'Dividir la cantidad diaria entre ambas comidas', 1);
INSERT INTO recordatorios (id, mascotaId, titulo, descripcion, fechaHora, activo) VALUES (7001, 2001, 'Revisión de Lila', 'Llevar su carnet y la receta anterior', 1796396400000, 1);
COMMIT;
