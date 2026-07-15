
-- BASE DE DATOS: Concesionaria
-- Proyecto: Sistema de gestión para concesionaria de automóviles

-- Credenciales de la aplicación:
--   Correo: admin@prueba.com
--   Contraseña: administrador

-- La contraseña se guarda con AES/ECB/PKCS5Padding y Base64,
-- usando la clave definida en clases.Encriptador:
-- NTYnu4FRL9sfr2M/TfR14g==

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

DROP DATABASE IF EXISTS `Concesionaria`;

CREATE DATABASE `Concesionaria`
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_0900_ai_ci;

USE `Concesionaria`;


CREATE TABLE `administrador` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `nombre` VARCHAR(50) NOT NULL,
    `apellido` VARCHAR(50) NOT NULL,
    `correo` VARCHAR(50) NOT NULL,
    `contraseña` VARCHAR(300) NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uq_administrador_correo` (`correo`)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `autos` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `marca` VARCHAR(30) NOT NULL,
    `modelo` VARCHAR(30) NOT NULL,
    `precio` DECIMAL(15,2) NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uq_auto_marca_modelo` (`marca`, `modelo`),
    CONSTRAINT `chk_auto_precio_positivo`
        CHECK (`precio` > 0)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `cliente` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `nombre` VARCHAR(50) NOT NULL,
    `apellido` VARCHAR(50) NOT NULL,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `direcciones` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `calle` VARCHAR(50) NOT NULL,
    `numero` INT NOT NULL,
    `ciudad` VARCHAR(50) NOT NULL,
    `cp` INT NOT NULL,
    `colonia` VARCHAR(50) NOT NULL,
    `id_cliente` INT NOT NULL,
    PRIMARY KEY (`id`),
    KEY `idx_direcciones_cliente` (`id_cliente`),
    CONSTRAINT `fk_direccion_cliente`
        FOREIGN KEY (`id_cliente`)
        REFERENCES `cliente` (`id`)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT `chk_direccion_numero`
        CHECK (`numero` >= 0),
    CONSTRAINT `chk_direccion_cp`
        CHECK (`cp` BETWEEN 0 AND 99999)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `tarjetas` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `noTarjeta` CHAR(16) NOT NULL,
    `id_cliente` INT NOT NULL,
    `banco` VARCHAR(30) NOT NULL,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uq_tarjeta_cliente_numero`
        (`id_cliente`, `noTarjeta`),
    KEY `idx_tarjetas_cliente` (`id_cliente`),
    CONSTRAINT `fk_tarjeta_cliente`
        FOREIGN KEY (`id_cliente`)
        REFERENCES `cliente` (`id`)
        ON DELETE CASCADE
        ON UPDATE CASCADE
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `almacen` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `id_auto` INT NOT NULL,
    `cantidad` INT NOT NULL DEFAULT 0,
    PRIMARY KEY (`id`),
    UNIQUE KEY `uq_almacen_auto` (`id_auto`),
    CONSTRAINT `fk_almacen_auto`
        FOREIGN KEY (`id_auto`)
        REFERENCES `autos` (`id`)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT `chk_almacen_cantidad`
        CHECK (`cantidad` >= 0)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `ventas` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `id_administrador` INT NOT NULL,
    `id_cliente` INT DEFAULT NULL,
    `id_auto` INT DEFAULT NULL,
    `cantidad` INT NOT NULL,
    `fecha` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    `id_direccion` INT DEFAULT NULL,
    `id_tarjeta` INT DEFAULT NULL,
    `subtotal` DECIMAL(15,2) NOT NULL,
    PRIMARY KEY (`id`),
    KEY `idx_ventas_administrador` (`id_administrador`),
    KEY `idx_ventas_cliente` (`id_cliente`),
    KEY `idx_ventas_auto` (`id_auto`),
    KEY `idx_ventas_direccion` (`id_direccion`),
    KEY `idx_ventas_tarjeta` (`id_tarjeta`),
    CONSTRAINT `fk_venta_administrador`
        FOREIGN KEY (`id_administrador`)
        REFERENCES `administrador` (`id`)
        ON UPDATE CASCADE,
    CONSTRAINT `fk_venta_cliente`
        FOREIGN KEY (`id_cliente`)
        REFERENCES `cliente` (`id`)
        ON DELETE SET NULL
        ON UPDATE CASCADE,
    CONSTRAINT `fk_venta_auto`
        FOREIGN KEY (`id_auto`)
        REFERENCES `autos` (`id`)
        ON DELETE SET NULL
        ON UPDATE CASCADE,
    CONSTRAINT `fk_venta_direccion`
        FOREIGN KEY (`id_direccion`)
        REFERENCES `direcciones` (`id`)
        ON DELETE SET NULL
        ON UPDATE CASCADE,
    CONSTRAINT `fk_venta_tarjeta`
        FOREIGN KEY (`id_tarjeta`)
        REFERENCES `tarjetas` (`id`)
        ON DELETE SET NULL
        ON UPDATE CASCADE,
    CONSTRAINT `chk_venta_cantidad`
        CHECK (`cantidad` > 0),
    CONSTRAINT `chk_venta_subtotal`
        CHECK (`subtotal` >= 0)
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `registro` (
    `id` INT NOT NULL AUTO_INCREMENT,
    `id_administrador` INT NOT NULL,
    `accion` VARCHAR(50) NOT NULL,
    `id_auto` INT DEFAULT NULL,
    `id_cliente` INT DEFAULT NULL,
    `id_ventas` INT DEFAULT NULL,
    `fecha` TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`),
    KEY `idx_registro_administrador` (`id_administrador`),
    KEY `idx_registro_auto` (`id_auto`),
    KEY `idx_registro_cliente` (`id_cliente`),
    KEY `idx_registro_venta` (`id_ventas`),
    CONSTRAINT `fk_registro_administrador`
        FOREIGN KEY (`id_administrador`)
        REFERENCES `administrador` (`id`)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT `fk_registro_auto`
        FOREIGN KEY (`id_auto`)
        REFERENCES `autos` (`id`)
        ON DELETE SET NULL
        ON UPDATE CASCADE,
    CONSTRAINT `fk_registro_cliente`
        FOREIGN KEY (`id_cliente`)
        REFERENCES `cliente` (`id`)
        ON DELETE SET NULL
        ON UPDATE CASCADE,
    CONSTRAINT `fk_registro_venta`
        FOREIGN KEY (`id_ventas`)
        REFERENCES `ventas` (`id`)
        ON DELETE SET NULL
        ON UPDATE CASCADE
) ENGINE=InnoDB
  DEFAULT CHARSET=utf8mb4
  COLLATE=utf8mb4_0900_ai_ci;




-- ============================================================



INSERT INTO `administrador`
    (`id`, `nombre`, `apellido`, `correo`, `contraseña`)
VALUES
    (1, 'Administrador', 'Prueba',
     'admin@prueba.com',
     'NTYnu4FRL9sfr2M/TfR14g==');

INSERT INTO `cliente`
    (`id`, `nombre`, `apellido`)
VALUES
    (1, 'Jaime Adrian', 'Ortega Cabrera');

INSERT INTO `direcciones`
    (`id`, `calle`, `numero`, `ciudad`, `cp`, `colonia`, `id_cliente`)
VALUES
    (1, 'Avenida', 123, 'Ciudad ', 50000, 'Colonia', 1);
INSERT INTO `tarjetas`
    (`id`, `noTarjeta`, `id_cliente`, `banco`)
VALUES
    (1, '4242424242424242', 1, 'BBVA');

INSERT INTO `autos`
    (`id`, `marca`, `modelo`, `precio`)
VALUES
(1, 'Porsche', '911', 2807250.00),
(2, 'Porsche', '911 Sport', 3206250.00),
(3, 'Nissan', 'Skyline R36', 1950000.00),
(4, 'Nissan', 'Skyline R36 Sport', 2242500.00),
(5, 'Honda', 'Civic 2000', 187775.00),
(6, 'Honda', 'Civic 2000 Premium', 217375.00),
(7, 'Toyota', 'Corolla', 499550.00),
(8, 'Toyota', 'Corolla Sport', 533500.00),
(9, 'Toyota', 'Camry', 712950.00),
(10, 'Toyota', 'Camry Sport', 826875.00),
(11, 'Toyota', 'RAV4', 679650.00),
(12, 'Toyota', 'RAV4 Premium', 793500.00),
(13, 'Toyota', 'Hilux', 725000.00),
(14, 'Toyota', 'Hilux Sport', 851875.00),
(15, 'Toyota', 'Tacoma', 938875.00),
(16, 'Toyota', 'Tacoma Sport', 1017500.00),
(17, 'Toyota', 'Tundra', 1318400.00),
(18, 'Toyota', 'Tundra Premium', 1440000.00),
(19, 'Toyota', 'Land Cruiser', 2308600.00),
(20, 'Toyota', 'Land Cruiser Sport', 2737000.00),
(21, 'Toyota', 'Yaris', 329975.00),
(22, 'Toyota', 'Yaris Sport', 393625.00),
(23, 'Honda', 'Civic', 595000.00),
(24, 'Honda', 'Civic Premium', 654500.00),
(25, 'Honda', 'Accord', 786625.00),
(26, 'Honda', 'Accord Sport', 871875.00),
(27, 'Honda', 'CR-V', 844600.00),
(28, 'Honda', 'CR-V Sport', 943000.00),
(29, 'Honda', 'HR-V', 567450.00),
(30, 'Honda', 'HR-V Premium', 687375.00),
(31, 'Honda', 'Pilot', 1172150.00),
(32, 'Honda', 'Pilot Sport', 1309000.00),
(33, 'Honda', 'Ridgeline', 995000.00),
(34, 'Honda', 'Ridgeline Sport', 1119375.00),
(35, 'Honda', 'City', 411075.00),
(36, 'Honda', 'City Premium', 465750.00),
(37, 'Nissan', 'Sentra', 525300.00),
(38, 'Nissan', 'Sentra Sport', 599250.00),
(39, 'Nissan', 'Versa', 354050.00),
(40, 'Nissan', 'Versa Sport', 401500.00),
(41, 'Nissan', 'Altima', 679650.00),
(42, 'Nissan', 'Altima Premium', 776250.00),
(43, 'Nissan', 'Kicks', 515000.00),
(44, 'Nissan', 'Kicks Sport', 592250.00),
(45, 'Nissan', 'X-Trail', 746025.00),
(46, 'Nissan', 'X-Trail Sport', 863625.00),
(47, 'Nissan', 'Frontier', 829150.00),
(48, 'Nissan', 'Frontier Premium', 885500.00),
(49, 'Nissan', 'Z', 1406500.00),
(50, 'Nissan', 'Z Sport', 1631250.00),
(51, 'Mazda', 'Mazda2', 359525.00),
(52, 'Mazda', 'Mazda2 Sport', 419750.00),
(53, 'Mazda', 'Mazda3', 485000.00),
(54, 'Mazda', 'Mazda3 Premium', 569875.00),
(55, 'Mazda', 'CX-30', 563325.00),
(56, 'Mazda', 'CX-30 Sport', 610500.00),
(57, 'Mazda', 'CX-5', 684950.00),
(58, 'Mazda', 'CX-5 Sport', 748125.00),
(59, 'Mazda', 'CX-50', 780850.00),
(60, 'Mazda', 'CX-50 Premium', 925750.00),
(61, 'Mazda', 'CX-90', 1063800.00),
(62, 'Mazda', 'CX-90 Sport', 1269000.00),
(63, 'Ford', 'Mustang', 1260000.00),
(64, 'Ford', 'Mustang Sport', 1386000.00),
(65, 'Ford', 'F-150', 1370250.00),
(66, 'Ford', 'F-150 Premium', 1518750.00),
(67, 'Ford', 'Ranger', 880650.00),
(68, 'Ford', 'Ranger Sport', 983250.00),
(69, 'Ford', 'Explorer', 1159150.00),
(70, 'Ford', 'Explorer Sport', 1404125.00),
(71, 'Ford', 'Bronco', 1472575.00),
(72, 'Ford', 'Bronco Premium', 1644500.00),
(73, 'Ford', 'Escape', 735000.00),
(74, 'Ford', 'Escape Sport', 826875.00),
(75, 'Ford', 'Maverick', 705425.00),
(76, 'Ford', 'Maverick Sport', 799250.00),
(77, 'Ford', 'Edge', 942450.00),
(78, 'Ford', 'Edge Premium', 1075125.00),
(79, 'Chevrolet', 'Aveo', 305550.00),
(80, 'Chevrolet', 'Aveo Sport', 346500.00),
(81, 'Chevrolet', 'Onix', 389075.00),
(82, 'Chevrolet', 'Onix Sport', 444375.00),
(83, 'Chevrolet', 'Cavalier', 485000.00),
(84, 'Chevrolet', 'Cavalier Premium', 557750.00),
(85, 'Chevrolet', 'Tracker', 522725.00),
(86, 'Chevrolet', 'Tracker Sport', 605125.00),
(87, 'Chevrolet', 'Equinox', 757050.00),
(88, 'Chevrolet', 'Equinox Sport', 808500.00),
(89, 'Chevrolet', 'Tahoe', 1707200.00),
(90, 'Chevrolet', 'Tahoe Premium', 1980000.00),
(91, 'Chevrolet', 'Silverado', 1162300.00),
(92, 'Chevrolet', 'Silverado Sport', 1357000.00),
(93, 'Chevrolet', 'Camaro', 1390000.00),
(94, 'Chevrolet', 'Camaro Sport', 1633250.00),
(95, 'Volkswagen', 'Jetta', 522725.00),
(96, 'Volkswagen', 'Jetta Premium', 566500.00),
(97, 'Volkswagen', 'Golf GTI', 839450.00),
(98, 'Volkswagen', 'Golf GTI Sport', 916875.00),
(99, 'Volkswagen', 'Taos', 606250.00),
(100, 'Volkswagen', 'Taos Sport', 718750.00),
(101, 'Volkswagen', 'Tiguan', 763375.00),
(102, 'Volkswagen', 'Tiguan Premium', 910625.00),
(103, 'Volkswagen', 'Teramont', 1090000.00),
(104, 'Volkswagen', 'Teramont Sport', 1199000.00),
(105, 'Volkswagen', 'Virtus', 390775.00),
(106, 'Volkswagen', 'Virtus Sport', 433125.00),
(107, 'BMW', 'Serie 2', 1024850.00),
(108, 'BMW', 'Serie 2 Premium', 1144250.00),
(109, 'BMW', 'Serie 3', 1144600.00),
(110, 'BMW', 'Serie 3 Sport', 1386500.00),
(111, 'BMW', 'Serie 5', 1556300.00),
(112, 'BMW', 'Serie 5 Sport', 1738000.00),
(113, 'BMW', 'X1', 1120000.00),
(114, 'BMW', 'X1 Premium', 1260000.00),
(115, 'BMW', 'X3', 1410850.00),
(116, 'BMW', 'X3 Sport', 1598500.00),
(117, 'BMW', 'X5', 1946700.00),
(118, 'BMW', 'X5 Sport', 2220750.00),
(119, 'Mercedes-Benz', 'Clase A', 955450.00),
(120, 'Mercedes-Benz', 'Clase A Premium', 1083500.00),
(121, 'Mercedes-Benz', 'Clase C', 1270650.00),
(122, 'Mercedes-Benz', 'Clase C Sport', 1451250.00),
(123, 'Mercedes-Benz', 'Clase E', 1790000.00),
(124, 'Mercedes-Benz', 'Clase E Sport', 2058500.00),
(125, 'Mercedes-Benz', 'GLA', 1106350.00),
(126, 'Mercedes-Benz', 'GLA Premium', 1280750.00),
(127, 'Mercedes-Benz', 'GLC', 1534700.00),
(128, 'Mercedes-Benz', 'GLC Sport', 1639000.00),
(129, 'Mercedes-Benz', 'Clase G', 4064300.00),
(130, 'Mercedes-Benz', 'Clase G Sport', 4713750.00),
(131, 'Audi', 'A3', 920975.00),
(132, 'Audi', 'A3 Premium', 1075250.00),
(133, 'Audi', 'A4', 1190000.00),
(134, 'Audi', 'A4 Sport', 1398250.00),
(135, 'Audi', 'A6', 1715350.00),
(136, 'Audi', 'A6 Sport', 1859000.00),
(137, 'Audi', 'Q3', 1081500.00),
(138, 'Audi', 'Q3 Premium', 1181250.00),
(139, 'Audi', 'Q5', 1348300.00),
(140, 'Audi', 'Q5 Sport', 1598500.00),
(141, 'Audi', 'Q7', 1910900.00),
(142, 'Audi', 'Q7 Sport', 2279500.00),
(143, 'Hyundai', 'Grand i10', 295000.00),
(144, 'Hyundai', 'Grand i10 Premium', 324500.00),
(145, 'Hyundai', 'Elantra', 522725.00),
(146, 'Hyundai', 'Elantra Sport', 579375.00),
(147, 'Hyundai', 'Creta', 499550.00),
(148, 'Hyundai', 'Creta Sport', 557750.00),
(149, 'Hyundai', 'Tucson', 664450.00),
(150, 'Hyundai', 'Tucson Premium', 804875.00),
(151, 'Hyundai', 'Santa Fe', 970225.00),
(152, 'Hyundai', 'Santa Fe Sport', 1083500.00),
(153, 'Hyundai', 'Palisade', 1190000.00),
(154, 'Hyundai', 'Palisade Sport', 1338750.00),
(155, 'Kia', 'K3', 411075.00),
(156, 'Kia', 'K3 Premium', 465750.00),
(157, 'Kia', 'Forte', 499550.00),
(158, 'Kia', 'Forte Sport', 569875.00),
(159, 'Kia', 'Seltos', 528650.00),
(160, 'Kia', 'Seltos Sport', 599500.00),
(161, 'Kia', 'Sportage', 684575.00),
(162, 'Kia', 'Sportage Premium', 781875.00),
(163, 'Kia', 'Sorento', 945000.00),
(164, 'Kia', 'Sorento Sport', 1086750.00),
(165, 'Kia', 'Telluride', 1212925.00),
(166, 'Kia', 'Telluride Sport', 1404125.00),
(167, 'Subaru', 'Impreza', 612850.00),
(168, 'Subaru', 'Impreza Premium', 654500.00),
(169, 'Subaru', 'Crosstrek', 645050.00),
(170, 'Subaru', 'Crosstrek Sport', 748125.00),
(171, 'Subaru', 'Forester', 773225.00),
(172, 'Subaru', 'Forester Sport', 902750.00),
(173, 'Subaru', 'Outback', 965000.00),
(174, 'Subaru', 'Outback Premium', 1133875.00),
(175, 'Subaru', 'WRX', 928725.00),
(176, 'Subaru', 'WRX Sport', 1006500.00),
(177, 'Volvo', 'S60', 1122700.00),
(178, 'Volvo', 'S60 Sport', 1226250.00),
(179, 'Volvo', 'XC40', 1115500.00),
(180, 'Volvo', 'XC40 Premium', 1322500.00),
(181, 'Volvo', 'XC60', 1467650.00),
(182, 'Volvo', 'XC60 Sport', 1750750.00),
(183, 'Volvo', 'XC90', 1980000.00),
(184, 'Volvo', 'XC90 Sport', 2178000.00),
(185, 'Volvo', 'EX30', 908425.00),
(186, 'Volvo', 'EX30 Premium', 1006875.00),
(187, 'Lexus', 'IS', 1215400.00),
(188, 'Lexus', 'IS Sport', 1357000.00),
(189, 'Lexus', 'ES', 1251300.00),
(190, 'Lexus', 'ES Sport', 1515750.00),
(191, 'Lexus', 'NX', 1467650.00),
(192, 'Lexus', 'NX Premium', 1639000.00),
(193, 'Lexus', 'RX', 1890000.00),
(194, 'Lexus', 'RX Sport', 2126250.00),
(195, 'Lexus', 'LX', 2831850.00),
(196, 'Lexus', 'LX Sport', 3208500.00),
(197, 'Infiniti', 'Q50', 1215400.00),
(198, 'Infiniti', 'Q50 Premium', 1386500.00),
(199, 'Infiniti', 'QX50', 1348300.00),
(200, 'Infiniti', 'QX50 Sport', 1529000.00),
(201, 'Infiniti', 'QX60', 1664650.00),
(202, 'Infiniti', 'QX60 Sport', 1901250.00),
(203, 'Infiniti', 'QX80', 2290000.00),
(204, 'Infiniti', 'QX80 Premium', 2633500.00),
(205, 'Porsche', '718 Cayman', 1918350.00),
(206, 'Porsche', '718 Cayman Sport', 2220750.00),
(207, 'Porsche', 'Macan', 1843700.00),
(208, 'Porsche', 'Macan Sport', 1969000.00),
(209, 'Porsche', 'Cayenne', 2318300.00),
(210, 'Porsche', 'Cayenne Premium', 2688750.00),
(211, 'Porsche', 'Taycan', 2649650.00),
(212, 'Porsche', 'Taycan Sport', 3093500.00),
(213, 'Tesla', 'Model 3', 835000.00),
(214, 'Tesla', 'Model 3 Sport', 981125.00),
(215, 'Tesla', 'Model Y', 1009925.00),
(216, 'Tesla', 'Model Y Premium', 1094500.00),
(217, 'Tesla', 'Model S', 2049700.00),
(218, 'Tesla', 'Model S Sport', 2238750.00),
(219, 'Tesla', 'Model X', 2124300.00),
(220, 'Tesla', 'Model X Sport', 2518500.00),
(221, 'Jeep', 'Renegade', 566375.00),
(222, 'Jeep', 'Renegade Premium', 675625.00),
(223, 'Jeep', 'Compass', 685000.00),
(224, 'Jeep', 'Compass Sport', 753500.00),
(225, 'Jeep', 'Wrangler', 1207850.00),
(226, 'Jeep', 'Wrangler Sport', 1338750.00),
(227, 'Jeep', 'Cherokee', 942450.00),
(228, 'Jeep', 'Cherokee Premium', 1052250.00),
(229, 'Jeep', 'Grand Cherokee', 1445300.00),
(230, 'Jeep', 'Grand Cherokee Sport', 1750750.00),
(231, 'Mitsubishi', 'Mirage', 290575.00),
(232, 'Mitsubishi', 'Mirage Sport', 324500.00),
(233, 'Mitsubishi', 'L200', 695000.00),
(234, 'Mitsubishi', 'L200 Premium', 781875.00),
(235, 'Mitsubishi', 'Outlander', 796775.00),
(236, 'Mitsubishi', 'Outlander Sport', 902750.00),
(237, 'Mitsubishi', 'Eclipse Cross', 767350.00),
(238, 'Mitsubishi', 'Eclipse Cross Sport', 875375.00),
(239, 'Renault', 'Kwid', 237650.00),
(240, 'Renault', 'Kwid Premium', 269500.00),
(241, 'Renault', 'Logan', 329975.00),
(242, 'Renault', 'Logan Sport', 376875.00);




INSERT INTO `almacen`
    (`id`, `id_auto`, `cantidad`)
VALUES
(1, 1, 9),
(2, 2, 13),
(3, 3, 16),
(4, 4, 24),
(5, 5, 23),
(6, 6, 8),
(7, 7, 8),
(8, 8, 19),
(9, 9, 15),
(10, 10, 3),
(11, 11, 22),
(12, 12, 14),
(13, 13, 6),
(14, 14, 25),
(15, 15, 13),
(16, 16, 9),
(17, 17, 20),
(18, 18, 20),
(19, 19, 4),
(20, 20, 4),
(21, 21, 11),
(22, 22, 15),
(23, 23, 18),
(24, 24, 26),
(25, 25, 25),
(26, 26, 10),
(27, 27, 9),
(28, 28, 21),
(29, 29, 16),
(30, 30, 5),
(31, 31, 23),
(32, 32, 16),
(33, 33, 7),
(34, 34, 27),
(35, 35, 14),
(36, 36, 11),
(37, 37, 0),
(38, 38, 22),
(39, 39, 5),
(40, 40, 6),
(41, 41, 12),
(42, 42, 17),
(43, 43, 19),
(44, 44, 28),
(45, 45, 3),
(46, 46, 0),
(47, 47, 10),
(48, 48, 23),
(49, 49, 17),
(50, 50, 7),
(51, 51, 24),
(52, 52, 18),
(53, 53, 8),
(54, 54, 2),
(55, 55, 15),
(56, 56, 13),
(57, 57, 22),
(58, 58, 24),
(59, 59, 6),
(60, 60, 8),
(61, 61, 13),
(62, 62, 19),
(63, 63, 20),
(64, 64, 3),
(65, 65, 4),
(66, 66, 14),
(67, 67, 11),
(68, 68, 25),
(69, 69, 18),
(70, 70, 9),
(71, 71, 25),
(72, 72, 20),
(73, 73, 9),
(74, 74, 4),
(75, 75, 0),
(76, 76, 15),
(77, 77, 23),
(78, 78, 26),
(79, 79, 7),
(80, 80, 10),
(81, 81, 14),
(82, 82, 21),
(83, 83, 21),
(84, 84, 5),
(85, 85, 5),
(86, 86, 16),
(87, 87, 12),
(88, 88, 27),
(89, 89, 19),
(90, 90, 11),
(91, 91, 3),
(92, 92, 0),
(93, 93, 10),
(94, 94, 6),
(95, 95, 17),
(96, 96, 17),
(97, 97, 24),
(98, 98, 28),
(99, 99, 8),
(100, 100, 12),
(101, 101, 15),
(102, 102, 23),
(103, 103, 22),
(104, 104, 7),
(105, 105, 6),
(106, 106, 18),
(107, 107, 13),
(108, 108, 2),
(109, 109, 20),
(110, 110, 13),
(111, 111, 4),
(112, 112, 24),
(113, 113, 0),
(114, 114, 8),
(115, 115, 18),
(116, 116, 19),
(117, 117, 25),
(118, 118, 3),
(119, 119, 9),
(120, 120, 14),
(121, 121, 16),
(122, 122, 25),
(123, 123, 23),
(124, 124, 9),
(125, 125, 7),
(126, 126, 20),
(127, 127, 14),
(128, 128, 4),
(129, 129, 21),
(130, 130, 15),
(131, 131, 5),
(132, 132, 26),
(133, 133, 12),
(134, 134, 10),
(135, 135, 19),
(136, 136, 21),
(137, 137, 3),
(138, 138, 0),
(139, 139, 10),
(140, 140, 16),
(141, 141, 17),
(142, 142, 27),
(143, 143, 24),
(144, 144, 11),
(145, 145, 8),
(146, 146, 22),
(147, 147, 15),
(148, 148, 6),
(149, 149, 22),
(150, 150, 17),
(151, 151, 0),
(152, 152, 28),
(153, 153, 13),
(154, 154, 12),
(155, 155, 20),
(156, 156, 23),
(157, 157, 4),
(158, 158, 7),
(159, 159, 11),
(160, 160, 18),
(161, 161, 18),
(162, 162, 2),
(163, 163, 25),
(164, 164, 13),
(165, 165, 9),
(166, 166, 24),
(167, 167, 16),
(168, 168, 8),
(169, 169, 23),
(170, 170, 19),
(171, 171, 7),
(172, 172, 3),
(173, 173, 14),
(174, 174, 14),
(175, 175, 21),
(176, 176, 25),
(177, 177, 5),
(178, 178, 9),
(179, 179, 12),
(180, 180, 20),
(181, 181, 19),
(182, 182, 4),
(183, 183, 3),
(184, 184, 0),
(185, 185, 10),
(186, 186, 26),
(187, 187, 17),
(188, 188, 10),
(189, 189, 0),
(190, 190, 21),
(191, 191, 8),
(192, 192, 5),
(193, 193, 15),
(194, 194, 16),
(195, 195, 22),
(196, 196, 27),
(197, 197, 6),
(198, 198, 11),
(199, 199, 13),
(200, 200, 22),
(201, 201, 20),
(202, 202, 6),
(203, 203, 4),
(204, 204, 17),
(205, 205, 11),
(206, 206, 28),
(207, 207, 18),
(208, 208, 12),
(209, 209, 25),
(210, 210, 23),
(211, 211, 9),
(212, 212, 7),
(213, 213, 16),
(214, 214, 18),
(215, 215, 23),
(216, 216, 2),
(217, 217, 7),
(218, 218, 13),
(219, 219, 14),
(220, 220, 24),
(221, 221, 21),
(222, 222, 8),
(223, 223, 5),
(224, 224, 19),
(225, 225, 12),
(226, 226, 3),
(227, 227, 0),
(228, 228, 14),
(229, 229, 3),
(230, 230, 0),
(231, 231, 10),
(232, 232, 9),
(233, 233, 17),
(234, 234, 20),
(235, 235, 24),
(236, 236, 4),
(237, 237, 8),
(238, 238, 15),
(239, 239, 15),
(240, 240, 26),
(241, 241, 22),
(242, 242, 10);


INSERT INTO `ventas`
    (`id`, `id_administrador`, `id_cliente`, `id_auto`,
     `cantidad`, `fecha`, `id_direccion`, `id_tarjeta`, `subtotal`)
VALUES
    (1, 1, 1, 1, 1, '2026-07-10 10:00:00', 1, 1, 2807250.00),
    (2, 1, 1, 3, 1, '2026-07-11 12:30:00', 1, 1, 1950000.00),
    (3, 1, 1, 5, 1, '2026-07-12 16:45:00', 1, 1, 187775.00);

INSERT INTO `registro`
    (`id`, `id_administrador`, `accion`,
     `id_auto`, `id_cliente`, `id_ventas`, `fecha`)
VALUES
    (1, 1, 'Creó una venta', NULL, NULL, 1, '2026-07-10 10:00:01'),
    (2, 1, 'Creó una venta', NULL, NULL, 2, '2026-07-11 12:30:01'),
    (3, 1, 'Creó una venta', NULL, NULL, 3, '2026-07-12 16:45:01');

ALTER TABLE `administrador` AUTO_INCREMENT = 2;
ALTER TABLE `cliente` AUTO_INCREMENT = 2;
ALTER TABLE `direcciones` AUTO_INCREMENT = 2;
ALTER TABLE `tarjetas` AUTO_INCREMENT = 2;
ALTER TABLE `ventas` AUTO_INCREMENT = 4;
ALTER TABLE `registro` AUTO_INCREMENT = 4;
ALTER TABLE `autos` AUTO_INCREMENT = 243;
ALTER TABLE `almacen` AUTO_INCREMENT = 243;

SET FOREIGN_KEY_CHECKS = 1;

-- ============================================================


SELECT 'administradores' AS tabla, COUNT(*) AS total FROM `administrador`
UNION ALL
SELECT 'clientes', COUNT(*) FROM `cliente`
UNION ALL
SELECT 'direcciones', COUNT(*) FROM `direcciones`
UNION ALL
SELECT 'tarjetas', COUNT(*) FROM `tarjetas`
UNION ALL
SELECT 'autos', COUNT(*) FROM `autos`
UNION ALL
SELECT 'almacen', COUNT(*) FROM `almacen`
UNION ALL
SELECT 'ventas', COUNT(*) FROM `ventas`
UNION ALL
SELECT 'registro', COUNT(*) FROM `registro`;
