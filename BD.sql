-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: laboratorio
-- ------------------------------------------------------
-- Server version	8.0.42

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

--
-- Table structure for table `categories`
--

DROP TABLE IF EXISTS `categories`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `categories` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(60) DEFAULT NULL,
  `created` datetime DEFAULT NULL,
  `updated` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `categories`
--

LOCK TABLES `categories` WRITE;
/*!40000 ALTER TABLE `categories` DISABLE KEYS */;
INSERT INTO `categories` VALUES (4,'Disilicatio y silicatio de litio','2025-11-27 12:20:18','2025-11-27 12:20:18'),(5,'Implante','2025-11-27 12:23:30','2025-11-27 12:23:30'),(6,'Metal','2025-11-27 12:24:30','2025-11-27 12:24:30'),(7,'Acrilico','2025-11-27 12:27:26','2025-11-27 12:27:26'),(8,'Metal ceramica','2025-11-27 12:30:40','2025-11-27 12:30:40'),(9,'Composite','2025-11-27 12:31:01','2025-11-27 12:31:01'),(10,'Zirconia','2025-11-27 12:31:10','2025-11-27 12:31:10'),(11,'Removibles','2025-11-27 12:31:16','2025-11-27 12:31:16'),(12,'Flexibles','2025-11-27 12:31:21','2025-11-27 12:31:21'),(13,'Hibridos','2025-11-27 12:31:25','2025-11-27 12:31:25'),(14,'Trabajo especializado','2025-11-27 12:39:59','2025-11-27 12:39:59');
/*!40000 ALTER TABLE `categories` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `customers`
--

DROP TABLE IF EXISTS `customers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `customers` (
  `id` int NOT NULL,
  `full_name` varchar(60) DEFAULT NULL,
  `address` varchar(60) DEFAULT NULL,
  `telephone` varchar(20) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `created` datetime DEFAULT NULL,
  `updated` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `customers`
--

LOCK TABLES `customers` WRITE;
/*!40000 ALTER TABLE `customers` DISABLE KEYS */;
INSERT INTO `customers` VALUES (11,'jose','jo','7887887','oihoi@oih','2025-12-09 12:43:31','2025-12-09 12:43:31'),(12,'hhhh','qqqq','221212122','jose@jose','2025-07-09 16:24:29','2025-07-10 15:14:28');
/*!40000 ALTER TABLE `customers` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `employees`
--

DROP TABLE IF EXISTS `employees`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employees` (
  `id` int NOT NULL,
  `full_name` varchar(60) DEFAULT NULL,
  `username` varchar(60) DEFAULT NULL,
  `address` varchar(60) DEFAULT NULL,
  `telephone` varchar(20) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `rol` varchar(20) DEFAULT NULL,
  `created` datetime DEFAULT NULL,
  `updated` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employees`
--

LOCK TABLES `employees` WRITE;
/*!40000 ALTER TABLE `employees` DISABLE KEYS */;
INSERT INTO `employees` VALUES (1,'Cecilia Rojo','cecilia','Tamazula','6731004344','Cecilia@gmail.com','1111','ADMINISTRADOR','2025-11-25 20:10:46','2025-11-25 20:10:46'),(2,'Reyna Lopez','reyna','prado','6731336944','jaz@gmail.com','1111','AUXILIAR','2025-11-25 20:16:42','2025-12-09 12:34:18'),(11,'josee','josee','hhhh','s','hhh','1111','AUXILIAR','2025-07-07 16:06:26','2025-10-30 12:46:45'),(19,'jos','jos','wieu','382','woehuf@oich','1111','ADMINISTRADOR','2025-09-09 11:59:26','2025-12-09 12:45:40'),(123,'Jose Lara Valenzuela','jose','js','6665555','jose@gmail.com','1111','ADMINISTRADOR',NULL,'2025-12-09 12:45:55'),(130,'a','a','a','a','a','1111','AUXILIAR','2025-12-09 12:35:56','2025-12-09 12:36:04');
/*!40000 ALTER TABLE `employees` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `products`
--

DROP TABLE IF EXISTS `products`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `products` (
  `id` int NOT NULL AUTO_INCREMENT,
  `code` int DEFAULT NULL,
  `name` varchar(60) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `unit_price` double DEFAULT NULL,
  `product_quantity` int DEFAULT NULL,
  `created` datetime DEFAULT NULL,
  `updated` datetime DEFAULT NULL,
  `category_id` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `code_UNIQUE` (`code`),
  KEY `product_category_idx` (`category_id`),
  CONSTRAINT `product_category` FOREIGN KEY (`category_id`) REFERENCES `categories` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=59 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `products`
--

LOCK TABLES `products` WRITE;
/*!40000 ALTER TABLE `products` DISABLE KEYS */;
INSERT INTO `products` VALUES (1,1,'Corona estratificada','.',1600,356,'2025-07-27 20:03:19','2025-11-27 12:22:11',4),(3,3,'Incrustacion Inlay/Onlay/Overlay','.',1400,189,'2025-07-30 15:42:32','2025-11-27 12:22:54',4),(5,4,'Carilla estratificada','.',1600,15,'2025-07-30 16:43:43','2025-11-27 12:23:15',4),(13,2,'Corona monolitica','.',1500,2,'2025-11-25 20:35:25','2025-11-27 12:21:06',4),(14,5,'Metal- ceramica sobre implante','.',1000,NULL,'2025-11-27 12:24:19','2025-11-27 12:24:19',5),(15,6,'Endoposte','.',250,NULL,'2025-11-27 12:25:18','2025-11-27 12:25:47',6),(16,7,'Incrustacion Inlay/Onlay','.',350,NULL,'2025-11-27 12:26:43','2025-11-27 12:26:43',6),(17,8,'Corona','.',350,NULL,'2025-11-27 12:27:03','2025-11-27 12:27:03',6),(18,9,'Estructura','.',300,NULL,'2025-11-27 12:27:19','2025-11-27 12:27:19',6),(19,10,'Provisionales por unidad','.',150,NULL,'2025-11-27 12:28:10','2025-11-27 12:28:10',7),(20,11,'Provisionales de larga duraion','.',300,NULL,'2025-11-27 12:28:35','2025-11-27 12:28:35',7),(21,12,'Guardas de acrilico','.',500,6,'2025-11-27 12:28:57','2025-11-27 12:28:57',7),(22,13,'Guardas de acrilico de larga diracion','.',1000,NULL,'2025-11-27 12:29:36','2025-11-27 12:29:36',7),(23,14,'Guardas de acetato','.',150,NULL,'2025-11-27 12:30:00','2025-11-27 12:30:00',7),(24,15,'Placa parcial','.',1000,NULL,'2025-11-27 12:30:15','2025-11-27 12:30:15',7),(25,16,'Placa total','.',1000,NULL,'2025-11-27 12:30:29','2025-11-27 12:30:29',7),(26,17,'Corona Metal/Ceramica','.',700,NULL,'2025-11-27 12:32:15','2025-11-27 12:32:15',8),(27,18,'Corona Metal/Ceramicacollar-Less','.',800,NULL,'2025-11-27 12:33:01','2025-11-27 12:33:01',8),(28,19,'Incrustacion Inlay/Onlat','.',400,NULL,'2025-11-27 12:33:31','2025-11-27 12:34:53',9),(29,20,'Carilla-Chip','.',500,NULL,'2025-11-27 12:34:06','2025-11-27 12:34:46',9),(30,21,'Corona','.',600,NULL,'2025-11-27 12:34:18','2025-11-27 12:34:37',9),(31,22,'Corona monolitica','.',1200,NULL,'2025-11-27 12:35:37','2025-11-27 12:35:37',10),(32,23,'Corona estratificada','.',1700,NULL,'2025-11-27 12:35:51','2025-11-27 12:35:51',10),(33,24,'Removible unilaterales(incluye acrilicas)','.',1500,NULL,'2025-11-27 12:36:18','2025-11-27 12:36:26',11),(34,25,'Removible bilateral(inclute acrilicas)','.',3000,NULL,'2025-11-27 12:36:56','2025-11-27 12:36:56',11),(35,26,'Flexible unilateral(incluye acrilicas)','.',1350,NULL,'2025-11-27 12:37:23','2025-11-27 12:37:23',12),(36,27,'Flexible bilateral(inclute acrilicas)','.',2800,NULL,'2025-11-27 12:38:03','2025-11-27 12:38:03',12),(37,28,'Unilateral','.',1750,NULL,'2025-11-27 12:38:26','2025-11-27 12:38:26',13),(38,29,'Bilateral','.',3200,NULL,'2025-11-27 12:38:54','2025-11-27 12:38:54',13),(39,30,'Encerado de diagnostico','.',100,NULL,'2025-11-27 12:40:47','2025-11-27 12:40:47',14),(40,31,'Placas totales','.',1000,NULL,'2025-11-27 12:41:05','2025-11-27 12:41:05',14),(41,32,'Escaneo intraoral','.',600,NULL,'2025-11-27 12:41:20','2025-11-27 12:41:20',14),(42,33,'Impresiones 3D','.',500,NULL,'2025-11-27 12:41:41','2025-11-27 12:41:41',14),(43,34,'Cofia','.',300,NULL,'2025-11-27 12:42:12','2025-11-27 12:42:12',6),(44,35,'Incrustacion de resina','.',400,NULL,'2025-11-27 12:42:42','2025-11-27 12:42:42',6),(45,36,'Vaciados','.',200,NULL,'2025-11-27 12:43:58','2025-11-27 12:43:58',6),(46,37,'Placa provisional','.',500,NULL,'2025-11-27 12:44:25','2025-11-27 12:44:25',7),(47,38,'Placa de dientes de resina','.',1300,NULL,'2025-11-27 12:44:51','2025-11-27 12:44:51',7),(48,39,'Placa provisional total','.',1000,NULL,'2025-11-27 12:45:12','2025-11-27 12:45:12',7),(49,40,'Rebace de placa','.',500,NULL,'2025-11-27 12:45:36','2025-11-27 12:45:36',7),(50,41,'Impresion digital','.',500,NULL,'2025-11-27 12:45:58','2025-11-27 12:45:58',8),(51,42,'Collar Gles','.',800,NULL,'2025-11-27 12:46:27','2025-11-27 12:46:27',8),(52,43,'Carilla de zirconia','.',1200,NULL,'2025-11-27 12:46:55','2025-11-27 12:46:55',10),(53,45,'Reparacion de remo','.',300,3,'2025-11-27 12:48:30','2025-11-27 12:48:30',11),(54,46,'Remo bilateral esqueleto','.',1500,10,'2025-11-27 12:48:55','2025-11-27 12:48:55',11),(55,47,'Remo unilateral esqueleto','.',800,NULL,'2025-11-27 12:49:15','2025-11-27 12:49:15',11),(56,48,'Remo hibrido bilateral','.',3200,NULL,'2025-11-27 12:49:57','2025-11-27 12:50:11',12),(57,49,'Valplast unilateral','.',1350,NULL,'2025-11-27 12:51:22','2025-11-27 12:51:22',11),(58,50,'Valplast bilateral','.',2800,4,'2025-11-27 12:51:36','2025-11-27 12:51:36',11);
/*!40000 ALTER TABLE `products` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `purchase_details`
--

DROP TABLE IF EXISTS `purchase_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `purchase_details` (
  `id` int NOT NULL AUTO_INCREMENT,
  `purchase_price` double DEFAULT NULL,
  `purchase_amount` int DEFAULT NULL,
  `purchase_subtotal` double DEFAULT NULL,
  `purchase_id` int DEFAULT NULL,
  `product_id` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `purchase_purchase_detail_idx` (`purchase_id`),
  KEY `product_purchase_detail_idx` (`product_id`),
  CONSTRAINT `product_purchase_detail` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`),
  CONSTRAINT `purchase_purchase_detail` FOREIGN KEY (`purchase_id`) REFERENCES `purchases` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=54 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `purchase_details`
--

LOCK TABLES `purchase_details` WRITE;
/*!40000 ALTER TABLE `purchase_details` DISABLE KEYS */;
INSERT INTO `purchase_details` VALUES (12,23,2,46,15,1),(13,22,22,484,16,3),(14,20,2,40,17,3),(15,89,6,534,18,1),(16,80,2,160,18,3),(17,70,23,1610,19,1),(18,3,2,6,19,3),(19,200,2,400,20,3),(20,10,1,10,21,3),(21,12,3,36,22,1),(22,11,12,132,23,5),(23,20,1,20,24,5),(24,22,2,44,25,1),(25,22,2,44,25,3),(26,12,2,24,26,3),(27,12,2,24,27,3),(28,500,3,1500,28,3),(29,120,2,240,29,3),(30,12,12,144,30,3),(31,22,1,22,31,3),(32,111,12,1332,32,3),(33,22,12,264,33,1),(34,22,1,22,33,3),(35,12,8,96,34,3),(36,120,12,1440,35,3),(37,11,12,132,36,3),(38,90,8,720,37,3),(39,10,10,100,38,3),(40,120,2,240,39,5),(41,122,12,1464,39,3),(42,122,2,244,40,3),(43,40,300,12000,41,1),(44,100,2,200,41,3),(45,32,2,64,42,13),(46,23,1,23,43,3),(47,200,4,800,44,54),(48,2800,2,5600,44,58),(49,800,6,4800,45,54),(50,30,2,60,45,58),(51,60,6,360,46,21),(52,50,3,150,47,53),(53,300,4,1200,47,1);
/*!40000 ALTER TABLE `purchase_details` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `purchases`
--

DROP TABLE IF EXISTS `purchases`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `purchases` (
  `id` int NOT NULL AUTO_INCREMENT,
  `total` double DEFAULT NULL,
  `created` datetime DEFAULT NULL,
  `supplier_id` int DEFAULT NULL,
  `employee_id` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `purchase_supplier_idx` (`supplier_id`),
  KEY `purchase_employee_idx` (`employee_id`),
  CONSTRAINT `purchase_employee` FOREIGN KEY (`employee_id`) REFERENCES `employees` (`id`),
  CONSTRAINT `purchase_supplier` FOREIGN KEY (`supplier_id`) REFERENCES `suppliers` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=48 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `purchases`
--

LOCK TABLES `purchases` WRITE;
/*!40000 ALTER TABLE `purchases` DISABLE KEYS */;
INSERT INTO `purchases` VALUES (15,46,'2025-10-14 15:20:46',2,123),(16,484,'2025-10-15 07:15:25',1,123),(17,40,'2025-10-15 15:12:52',1,123),(18,694,'2025-10-15 15:21:26',1,123),(19,1616,'2025-10-15 15:28:39',1,123),(20,400,'2025-10-15 17:15:40',1,123),(21,10,'2025-10-15 17:17:14',3,123),(22,36,'2025-10-15 17:20:40',1,123),(23,132,'2025-10-15 17:23:47',1,123),(24,20,'2025-10-15 17:33:41',1,123),(25,88,'2025-10-20 19:26:57',1,123),(26,24,'2025-10-22 12:52:24',2,123),(27,24,'2025-10-22 12:56:26',2,123),(28,1500,'2025-10-23 19:02:22',1,123),(29,240,'2025-10-30 10:15:01',1,123),(30,144,'2025-10-30 11:56:40',2,123),(31,22,'2025-10-30 12:04:43',2,123),(32,1332,'2025-10-30 12:42:23',2,123),(33,286,'2025-10-30 12:43:50',2,123),(34,96,'2025-10-30 17:00:40',2,123),(35,1440,'2025-10-30 22:58:21',1,123),(36,132,'2025-11-24 18:38:47',2,123),(37,720,'2025-11-24 18:47:30',2,123),(38,100,'2025-11-24 18:55:59',1,123),(39,1704,'2025-11-25 20:15:24',3,1),(40,244,'2025-11-25 20:21:54',1,11),(41,12200,'2025-11-25 20:33:48',1,123),(42,64,'2025-11-25 20:36:19',1,1),(43,23,'2025-11-26 21:00:41',1,123),(44,6400,'2025-12-03 12:08:54',1,123),(45,4860,'2025-12-09 12:24:09',1,1),(46,360,'2025-12-09 12:49:18',1,123),(47,1350,'2025-12-09 13:00:40',1,123);
/*!40000 ALTER TABLE `purchases` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sale_details`
--

DROP TABLE IF EXISTS `sale_details`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sale_details` (
  `id` int NOT NULL,
  `sale_quantity` int DEFAULT NULL,
  `sale_price` double DEFAULT NULL,
  `sale_subtotal` double DEFAULT NULL,
  `product_id` int DEFAULT NULL,
  `sale_id` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `sale_details_product_idx` (`product_id`),
  KEY `sale_detai_sale_idx` (`sale_id`),
  CONSTRAINT `sale_details_product` FOREIGN KEY (`product_id`) REFERENCES `products` (`id`),
  CONSTRAINT `sale_sale_detail` FOREIGN KEY (`sale_id`) REFERENCES `sales` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sale_details`
--

LOCK TABLES `sale_details` WRITE;
/*!40000 ALTER TABLE `sale_details` DISABLE KEYS */;
/*!40000 ALTER TABLE `sale_details` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sales`
--

DROP TABLE IF EXISTS `sales`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `sales` (
  `id` int NOT NULL,
  `sale_date` datetime DEFAULT NULL,
  `total` double DEFAULT NULL,
  `customer_id` int DEFAULT NULL,
  `employee_id` int DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `sale_customer_idx` (`customer_id`),
  KEY `sale_employee_idx` (`employee_id`),
  CONSTRAINT `sale_customer` FOREIGN KEY (`customer_id`) REFERENCES `customers` (`id`),
  CONSTRAINT `sale_employee` FOREIGN KEY (`employee_id`) REFERENCES `employees` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sales`
--

LOCK TABLES `sales` WRITE;
/*!40000 ALTER TABLE `sales` DISABLE KEYS */;
/*!40000 ALTER TABLE `sales` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `suppliers`
--

DROP TABLE IF EXISTS `suppliers`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `suppliers` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(60) DEFAULT NULL,
  `description` varchar(255) DEFAULT NULL,
  `telephone` varchar(20) DEFAULT NULL,
  `address` varchar(60) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `city` varchar(60) DEFAULT NULL,
  `created` datetime DEFAULT NULL,
  `updated` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `suppliers`
--

LOCK TABLES `suppliers` WRITE;
/*!40000 ALTER TABLE `suppliers` DISABLE KEYS */;
INSERT INTO `suppliers` VALUES (1,'jose','jose','67310110124','prado 224','jose@jose','Guasave','2025-07-11 15:00:09','2025-07-17 11:19:57'),(2,'luis','bimbo','6731066015','prado 224','jose@laraa','Guamuchil','2025-07-16 12:42:02','2025-07-17 11:20:12'),(3,'qqqr','qqqq','1111','','qqqqq@qqq','Culiacan','2025-07-16 13:03:43','2025-07-17 11:19:24'),(4,'torke','r,prts','234234','sdasd','dkflskfl@gmail.com','Guamuchil','2025-12-09 13:03:14','2025-12-09 13:03:14');
/*!40000 ALTER TABLE `suppliers` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-12-21  3:59:10
