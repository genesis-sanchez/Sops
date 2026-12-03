-- Sops | Estructura SQLite de Room version 11
-- Generada a partir del esquema exportado por la aplicacion.
PRAGMA foreign_keys = ON;
BEGIN TRANSACTION;

CREATE TABLE IF NOT EXISTS `usuarios` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nombre` TEXT, `correo` TEXT NOT NULL COLLATE NOCASE, `contrasenaHash` TEXT, `fechaRegistro` TEXT);
CREATE UNIQUE INDEX IF NOT EXISTS `index_usuarios_correo` ON `usuarios` (`correo`);

CREATE TABLE IF NOT EXISTS `mascotas` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `usuarioId` INTEGER, `nombre` TEXT, `tipo` TEXT, `raza` TEXT, `edad` TEXT, `sexo` TEXT, `esterilizado` INTEGER NOT NULL, `fechaNacimiento` TEXT, `peso` TEXT, `fotoUri` TEXT, FOREIGN KEY(`usuarioId`) REFERENCES `usuarios`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE );
CREATE INDEX IF NOT EXISTS `index_mascotas_usuarioId` ON `mascotas` (`usuarioId`);

CREATE TABLE IF NOT EXISTS `salud` (`mascotaId` INTEGER NOT NULL, `alergias` TEXT, `enfermedades` TEXT, `antecedentes` TEXT, `observaciones` TEXT, PRIMARY KEY(`mascotaId`), FOREIGN KEY(`mascotaId`) REFERENCES `mascotas`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE );

CREATE TABLE IF NOT EXISTS `vacunas` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mascotaId` INTEGER, `nombre` TEXT, `dosis` INTEGER NOT NULL, `fecha` TEXT, `proximaFecha` TEXT, `aplicada` INTEGER NOT NULL, `veterinario` TEXT, `observaciones` TEXT, `recordatorio` INTEGER NOT NULL, FOREIGN KEY(`mascotaId`) REFERENCES `mascotas`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE );
CREATE INDEX IF NOT EXISTS `index_vacunas_mascotaId` ON `vacunas` (`mascotaId`);

CREATE TABLE IF NOT EXISTS `visitas_veterinarias` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mascotaId` INTEGER NOT NULL, `fecha` TEXT, `motivo` TEXT, `diagnostico` TEXT, `tratamiento` TEXT, `veterinario` TEXT, `clinica` TEXT, `peso` TEXT, `proximaRevision` TEXT, `observaciones` TEXT, FOREIGN KEY(`mascotaId`) REFERENCES `mascotas`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE );
CREATE INDEX IF NOT EXISTS `index_visitas_veterinarias_mascotaId` ON `visitas_veterinarias` (`mascotaId`);

CREATE TABLE IF NOT EXISTS `medicamentos` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mascotaId` INTEGER NOT NULL, `visitaId` INTEGER, `nombre` TEXT, `dosis` TEXT, `intervaloHoras` INTEGER NOT NULL, `fechaInicio` TEXT, `fechaFin` TEXT, `indicaciones` TEXT, `activo` INTEGER NOT NULL, FOREIGN KEY(`mascotaId`) REFERENCES `mascotas`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`visitaId`) REFERENCES `visitas_veterinarias`(`id`) ON UPDATE NO ACTION ON DELETE SET NULL );
CREATE INDEX IF NOT EXISTS `index_medicamentos_mascotaId` ON `medicamentos` (`mascotaId`);
CREATE INDEX IF NOT EXISTS `index_medicamentos_visitaId` ON `medicamentos` (`visitaId`);

CREATE TABLE IF NOT EXISTS `alimentacion` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mascotaId` INTEGER NOT NULL, `nombreAlimento` TEXT, `tipoAlimento` TEXT, `cantidad` TEXT, `unidad` TEXT, `vecesAlDia` INTEGER NOT NULL, `horarios` TEXT, `fechaInicio` TEXT, `fechaFin` TEXT, `observaciones` TEXT, `activo` INTEGER NOT NULL, FOREIGN KEY(`mascotaId`) REFERENCES `mascotas`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE );
CREATE INDEX IF NOT EXISTS `index_alimentacion_mascotaId` ON `alimentacion` (`mascotaId`);

CREATE TABLE IF NOT EXISTS `recordatorios` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `mascotaId` INTEGER NOT NULL, `titulo` TEXT, `descripcion` TEXT, `fechaHora` INTEGER NOT NULL, `activo` INTEGER NOT NULL, FOREIGN KEY(`mascotaId`) REFERENCES `mascotas`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE );
CREATE INDEX IF NOT EXISTS `index_recordatorios_mascotaId` ON `recordatorios` (`mascotaId`);

CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT);
INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0a2596cf09bf8f738bb1a0be3ddddc45');
COMMIT;
PRAGMA user_version = 11;
