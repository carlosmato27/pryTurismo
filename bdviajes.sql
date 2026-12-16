CREATE DATABASE  IF NOT EXISTS `bdviajes` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `bdviajes`;
-- MySQL dump 10.13  Distrib 8.0.44, for Win64 (x86_64)
--
-- Host: localhost    Database: bdviajes
-- ------------------------------------------------------
-- Server version	9.5.0

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
SET @MYSQLDUMP_TEMP_LOG_BIN = @@SESSION.SQL_LOG_BIN;
SET @@SESSION.SQL_LOG_BIN= 0;

--
-- GTID state at the beginning of the backup 
--

SET @@GLOBAL.GTID_PURGED=/*!80000 '+'*/ '57b0a5dd-b554-11f0-9c5f-a8a15953b6fd:1-1747';

--
-- Table structure for table `bus`
--

DROP TABLE IF EXISTS `bus`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `bus` (
  `BUSNRO` int NOT NULL,
  `PLACA` char(10) DEFAULT NULL,
  `CAPACIDAD` int DEFAULT NULL,
  PRIMARY KEY (`BUSNRO`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `bus`
--

LOCK TABLES `bus` WRITE;
/*!40000 ALTER TABLE `bus` DISABLE KEYS */;
INSERT INTO `bus` VALUES (1,'WH2145',40),(2,'MN1975',60),(3,'PQ5478',50),(4,'RP7812',40),(5,'TP3547',40);
/*!40000 ALTER TABLE `bus` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `chofer`
--

DROP TABLE IF EXISTS `chofer`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `chofer` (
  `IDCOD` char(4) NOT NULL,
  `CHONOM` varchar(30) DEFAULT NULL,
  `CHOFIN` date DEFAULT NULL,
  `CHOCAT` varchar(1) DEFAULT NULL,
  `CHOSBA` decimal(8,1) DEFAULT NULL,
  `CHO_DIRECCION` varchar(200) DEFAULT NULL,
  `CHO_TELEFONO` varchar(20) DEFAULT NULL,
  `CHO_EMAIL` varchar(100) DEFAULT NULL,
  `CHO_ESTADOCIVIL` varchar(20) DEFAULT NULL,
  `CHO_TIPOVEH` varchar(50) DEFAULT NULL,
  `CHO_DISPONIBILIDAD` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`IDCOD`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `chofer`
--

LOCK TABLES `chofer` WRITE;
/*!40000 ALTER TABLE `chofer` DISABLE KEYS */;
INSERT INTO `chofer` VALUES ('C001','PATRICIO HERRERA','1990-10-08','F',350.0,NULL,NULL,NULL,NULL,NULL,NULL),('C002','JORGE QUISPE','2001-04-07','C',200.0,NULL,NULL,NULL,NULL,NULL,NULL),('C003','EDWARD TEMPLE','2005-04-11','F',450.0,NULL,NULL,NULL,NULL,NULL,NULL),('C004','ELMER MORALES','1998-04-10','F',550.0,NULL,NULL,NULL,NULL,NULL,NULL),('C005','MARCOS CUEVA','1995-04-12','F',650.0,NULL,NULL,NULL,NULL,NULL,NULL),('C006','LUIS PRIETO','1998-04-12','F',350.0,NULL,NULL,NULL,NULL,NULL,NULL),('C007','ELOY LAZO','2004-04-12','F',350.0,NULL,NULL,NULL,NULL,NULL,NULL),('C008','JAIME BENAVIDEZ','2005-04-12','F',350.0,NULL,NULL,NULL,NULL,NULL,NULL);
/*!40000 ALTER TABLE `chofer` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `pasajeros`
--

DROP TABLE IF EXISTS `pasajeros`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `pasajeros` (
  `BOLNRO` char(6) NOT NULL,
  `VIANRO` char(6) DEFAULT NULL,
  `Nom_pas` varchar(30) DEFAULT NULL,
  `Nro_asi` decimal(2,0) DEFAULT NULL,
  `tipo` char(1) DEFAULT NULL,
  `pago` decimal(8,1) DEFAULT NULL,
  PRIMARY KEY (`BOLNRO`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `pasajeros`
--

LOCK TABLES `pasajeros` WRITE;
/*!40000 ALTER TABLE `pasajeros` DISABLE KEYS */;
INSERT INTO `pasajeros` VALUES ('000001','100001','CLAUDIA VASQUEZ',1,'E',40.0),('000002','100002','CARLOS PAREDES',2,'A',50.0),('000003','100001','JUAN SANCHEZ',3,'A',70.0),('000004','100001','ADELA MEZA',4,'N',70.0),('000005','100002','GLORIA DELGADO',12,'N',60.0),('000006','100001','VIRNA MEJIA',6,'E',70.0),('000007','100001','JOSE LINARES',7,'A',70.0),('000008','100002','JENIFER CRUZADO',8,'A',50.0),('000009','100002','RAMON CERCADO',9,'A',50.0),('000010','100001','TERESA EGUSQUIZA',10,'A',20.0),('000011','100001','CAROLINA RETAMOZO',11,'N',30.0),('000012','100002','SHANDY PAREDES',12,'A',40.0),('000013','100001','NURITH GUILLEN',13,'A',70.0),('000014','100002','DANIEL VERGARA',14,'N',50.0),('000015','100001','JOHANA LOPEZ',10,'A',70.0),('000016','100003','huachua Ernestina',11,'E',70.0),('000017','100004','Cardenas Juana',5,'A',70.0),('000018','100004','Leon Malpartida',2,'A',50.0),('000019','100004','Gonzales carrillo',4,'N',70.0),('000020','100005','Mio Gamboa',7,'A',70.0),('000021','100005','Maldonado Huaman',11,'A',70.0),('000022','100005','Gaspar Acosta',14,'E',60.0),('000023','100006','Echegaray Felix',10,'E',60.0),('000024','100006','Cano Siu',8,'N',70.0),('000025','100006','Melgarejo percy',9,'N',70.0),('000026','100006','Grijalva Alan ',13,'A',70.0),('000027','100007','Marin LOPEZ',5,'A',70.0),('000028','100007','JOHANA LOPEZ',14,'A',70.0),('000029','100008','huachua Ernestina',11,'N',70.0),('000030','100008','Cardenas Juana',5,'E',70.0),('000031','100009','Leon Malpartida',2,'N',70.0),('000032','100009','Gonzales carrillo',4,'E',70.0),('000033','100010','Mio Gamboa',7,'E',70.0),('000034','100011','Maldonado Huaman',11,'A',70.0),('000035','100012','Gaspar Acosta',14,'N',70.0),('000036','100013','Echegaray Felix',10,'A',70.0),('000037','100014','Cano Siu',8,'E',70.0),('000038','100015','Melgarejo percy',9,'N',70.0),('000039','100016','Grijalva Alan ',13,'A',70.0),('000040','100017','Marin LOPEZ',5,'N',70.0),('000041','100018','JOHANA LOPEZ',14,'E',70.0),('000042','100019','Cama Roxama',2,'N',70.0),('000043','100019','Lopez Donayre, juan',4,'E',70.0),('000044','100019','Lopez Vera, Ana',7,'E',70.0),('000045','100020','Maldonado Huaman',11,'A',70.0),('000046','100020','Diaz Gaspar Alicia',14,'N',70.0),('000047','100020','Pezo Zuta Eliana',10,'A',70.0),('000048','100021','Carrasco Cano Maribel',8,'E',70.0),('000049','100021','Quispe Rojas, percy',9,'N',70.0),('000050','100021','Grijalva Alan ',13,'A',70.0),('000051','100022','Marin LOPEZ',5,'N',70.0),('000052','100022','JOHANA LOPEZ',14,'E',70.0),('000053','100023','Sofia Mendoza',1,'A',70.0),('000054','100023','Jorge Castillo',2,'N',40.0),('000055','100023','Elena Rojas',3,'E',50.0),('000056','100024','Miguel Angel Poma',10,'A',70.0),('000057','100025','Patricia Vega',5,'A',70.0),('000058','100025','Raul Fernandez',6,'N',30.0),('000059','100026','Carmen Rosa Diaz',12,'E',60.0),('000060','100026','Victor Huaman',13,'A',70.0),('000061','100027','Lucia Campos',8,'N',40.0),('000062','100027','Roberto Silva',9,'A',70.0),('000063','100028','Andrea Morales',4,'E',60.0),('000064','100029','Fernando Ruiz',11,'A',70.0),('000065','100029','Monica Suarez',12,'N',30.0),('000066','100030','Gustavo Adolfo',7,'A',70.0),('000067','100030','Vanessa Ortiz',8,'E',50.0),('000068','100031','Javier Caceres',15,'A',85.0),('000069','100031','Renata Paz',16,'N',45.0),('000070','100031','Alfredo Gamarra',17,'E',65.0),('000071','100032','Diana Herrera',10,'A',95.0),('000072','100032','Esteban Soto',11,'N',47.0),('000073','100033','Patricia Lopez',22,'A',50.0),('000074','100034','Daniela Vargas',18,'E',50.0),('000075','100034','Ricardo Nuñez',19,'A',70.0),('000076','100035','Sofia Chavez',1,'N',30.0),('000077','100035','Emilio Rojas',2,'A',60.0),('000078','100036','Carla Torres',3,'E',45.0),('000079','100036','Mario Mendoza',4,'A',80.0),('000080','100037','Laura Paredes',20,'N',25.0),('000081','100037','Felix Ramos',21,'A',55.0),('000082','100038','Silvana Vidal',5,'E',30.0),('000083','100038','Oscar Gonzales',6,'A',35.0),('000084','100039','Maribel Polo',24,'N',45.0),('000085','100039','Julio Castro',25,'A',90.0),('000086','100040','Claudia Rivas',26,'E',40.0),('000087','100040','Pablo Flores',27,'A',65.0);
/*!40000 ALTER TABLE `pasajeros` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `ruta`
--

DROP TABLE IF EXISTS `ruta`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ruta` (
  `RUTCOD` varchar(4) NOT NULL,
  `RUTNOM` varchar(20) DEFAULT NULL,
  `pago_cho` decimal(8,1) DEFAULT NULL,
  PRIMARY KEY (`RUTCOD`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `ruta`
--

LOCK TABLES `ruta` WRITE;
/*!40000 ALTER TABLE `ruta` DISABLE KEYS */;
INSERT INTO `ruta` VALUES ('LMAR','AREQUIPA',35.0),('LMAY','AYACUCHO',170.0),('LMCH','CHICLAYO',80.0),('LMCZ','CUZCO',50.0),('LMHA','HUANCAVELICA',200.0),('LMHC','HUANUCO',120.0),('LMHZ','HUARAZ',70.0),('LMIC','ICA',50.0),('LMTA','TACNA',300.0),('LMTR','TRUJILLO',15.0);
/*!40000 ALTER TABLE `ruta` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `usuario`
--

DROP TABLE IF EXISTS `usuario`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuario` (
  `CODE` varchar(10) NOT NULL,
  `USUARIO` varchar(30) DEFAULT NULL,
  `NOMBRE` varchar(29) DEFAULT NULL,
  `CORREO` varchar(30) DEFAULT NULL,
  `TELEFONO` varchar(11) DEFAULT NULL,
  `pais` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`CODE`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `usuario`
--

LOCK TABLES `usuario` WRITE;
/*!40000 ALTER TABLE `usuario` DISABLE KEYS */;
INSERT INTO `usuario` VALUES ('user1','alfa','Carlos Diaz','TuGfa@gmail.com','3578420','Peruano'),('user10','123456','Jorge Ruiz','jruiz@yahoo.com','77788899','Bolivia'),('user11','acceso9','Sofia Castro','scastro@gmail.com','11122233','Paraguay'),('user12','admin22','Diego Morales','dmorales@outlook.com','88899900','Venezuela'),('user2','abcde','Juan Vera','jvera@gmail.com','5578420','Ecuador'),('user3','pass123','Maria Rodriguez','mrodriguez@hotmail.com','99887766','Peru'),('user4','clave456','Carlos Lopez','clopez@yahoo.com','5551122','Mexico'),('user5','segura789','Ana Gomez','agomez@gmail.com','33344455','Colombia'),('user6','contra1','Luis Martinez','lmartinez@outlook.com','66677788','Argentina'),('user7','abcde2','Elena Torres','etorres@gmail.com','22233344','Chile'),('user8','xyz000','Pedro Sanchez','psanchez@gmail.com','99900011','España'),('user9','qwerty8','Laura Diaz','ldiaz@hotmail.com','44455566','Uruguay');
/*!40000 ALTER TABLE `usuario` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `viaje`
--

DROP TABLE IF EXISTS `viaje`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `viaje` (
  `VIANRO` char(6) NOT NULL,
  `BUSNRO` decimal(2,0) DEFAULT NULL,
  `RUTCOD` varchar(4) DEFAULT NULL,
  `IDCOD` char(4) DEFAULT NULL,
  `VIAHRS` char(6) DEFAULT NULL,
  `VIAFCH` date DEFAULT NULL,
  `COSVIA` decimal(8,1) DEFAULT NULL,
  PRIMARY KEY (`VIANRO`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `viaje`
--

LOCK TABLES `viaje` WRITE;
/*!40000 ALTER TABLE `viaje` DISABLE KEYS */;
INSERT INTO `viaje` VALUES ('100001',1,'LMTA','C001','10:30','2023-04-12',70.0),('100002',2,'LMTA','C002','09:30','2023-04-12',60.0),('100003',3,'LMCZ','C003','11:30','2023-04-13',80.0),('100004',2,'LMCZ','C002','08:00','2023-04-13',90.0),('100005',1,'LMIC','C007','13:30','2023-04-13',60.0),('100006',4,'LMIC','C003','15:00','2023-04-14',50.0),('100007',5,'LMHZ','C002','21:30','2023-04-14',50.0),('100008',1,'LMHZ','C001','12:30','2023-04-14',60.0),('100009',3,'LMCH','C004','18:30','2023-04-15',70.0),('100010',4,'LMTR','C003','19:00','2023-04-15',70.0),('100011',2,'LMCZ','C005','19:40','2023-04-15',80.0),('100012',3,'LMIC','C003','17:00','2023-04-16',70.0),('100013',3,'LMHA','C002','18:40','2023-04-16',90.0),('100014',4,'LMAY','C003','19:00','2023-04-17',30.0),('100015',1,'LMTA','C002','19:00','2023-04-17',40.0),('100016',1,'LMCZ','C001','17:00','2023-04-18',50.0),('100017',4,'LMAR','C002','19:00','2023-04-18',70.0),('100018',2,'LMTR','C005','15:00','2023-04-19',60.0),('100019',3,'LMTR','C004','19:00','2023-04-19',60.0),('100020',4,'LMAY','C005','19:00','2023-04-18',70.0),('100021',3,'LMTR','C007','19:00','2023-04-19',60.0),('100022',4,'LMAY','C007','19:00','2023-04-19',70.0),('100023',1,'LMCZ','C001','07:30','2023-04-20',90.0),('100024',2,'LMTA','C004','13:00','2023-04-20',75.0),('100025',5,'LMIC','C002','16:45','2023-04-20',55.0),('100026',3,'LMAR','C006','20:00','2023-04-21',80.0),('100027',4,'LMTR','C003','22:15','2023-04-21',65.0),('100028',1,'LMHZ','C005','08:30','2023-04-21',60.0),('100029',2,'LMAY','C001','10:00','2023-04-22',40.0),('100030',3,'LMCH','C007','14:30','2023-04-22',70.0),('100031',5,'LMHA','C002','18:00','2023-04-22',85.0),('100032',4,'LMCZ','C004','06:00','2023-04-23',95.0),('100033',1,'LMIC','C003','12:30','2023-04-23',50.0),('100034',2,'LMTA','C006','21:00','2023-04-23',70.0),('100035',3,'LMTR','C005','23:30','2023-04-24',60.0),('100036',5,'LMAR','C001','09:15','2023-04-24',80.0),('100037',4,'LMHZ','C007','15:45','2023-04-24',55.0),('100038',1,'LMAY','C002','19:30','2023-04-25',35.0),('100039',2,'LMCZ','C003','08:45','2023-04-25',90.0),('100040',3,'LMCH','C006','11:20','2023-04-25',65.0),('100041',5,'LMHA','C004','17:15','2023-04-26',90.0),('100042',4,'LMTA','C005','20:40','2023-04-26',75.0),('100043',1,'LMTR','C007','05:30','2023-04-26',50.0),('100044',2,'LMIC','C001','10:10','2023-04-27',88.0),('100045',3,'LMCZ','C002','14:50','2023-04-27',62.0),('100046',5,'LMAR','C003','19:00','2023-04-27',93.0),('100047',4,'LMCH','C006','22:15','2023-04-28',78.0),('100048',1,'LMHZ','C005','07:45','2023-04-28',45.0),('100049',2,'LMAY','C004','12:00','2023-04-28',68.0),('100050',3,'LMHA','C007','16:30','2023-04-29',98.0),('100051',5,'LMTA','C001','20:05','2023-04-29',55.0),('100052',4,'LMTR','C002','08:25','2023-04-29',82.0),('100053',1,'LMCZ','C003','13:40','2023-04-30',71.0),('100054',2,'LMIC','C004','17:55','2023-04-30',64.0),('100055',3,'LMAR','C005','21:20','2023-04-30',87.0),('100056',5,'LMCH','C006','06:50','2023-05-01',73.0),('100057',4,'LMHZ','C007','11:15','2023-05-01',59.0),('100058',1,'LMTA','C001','15:35','2023-05-01',91.0),('100059',2,'LMHA','C002','19:40','2023-05-02',48.0),('100060',3,'LMAY','C003','23:10','2023-05-02',76.0),('100061',5,'LMTR','C004','09:00','2023-05-02',99.0),('100062',4,'LMIC','C005','13:20','2023-05-03',60.0);
/*!40000 ALTER TABLE `viaje` ENABLE KEYS */;
UNLOCK TABLES;
SET @@SESSION.SQL_LOG_BIN = @MYSQLDUMP_TEMP_LOG_BIN;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-16 18:15:46
