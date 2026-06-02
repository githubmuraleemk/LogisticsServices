-- MySQL dump 10.13  Distrib 8.0.40, for Win64 (x86_64)
--
-- Host: localhost    Database: logistics_services_db
-- ------------------------------------------------------
-- Server version	8.0.40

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
-- Table structure for table `parcel`
--

DROP TABLE IF EXISTS `parcel`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `parcel` (
  `parcel_id` bigint NOT NULL AUTO_INCREMENT,
  `tracking_number` varchar(255) DEFAULT NULL,
  `booking_date` datetime DEFAULT CURRENT_TIMESTAMP,
  `booking_branch_id` bigint DEFAULT NULL,
  `booking_regional_id` bigint DEFAULT NULL,
  `customer_id` bigint DEFAULT NULL,
  `destination_region_id` bigint DEFAULT NULL,
  `destination_branch_id` bigint DEFAULT NULL,
  `article_id` bigint DEFAULT NULL,
  `quantity` int DEFAULT NULL,
  `weight` double DEFAULT NULL,
  `payment_mode` varchar(255) DEFAULT NULL,
  `delivery_type` varchar(255) DEFAULT NULL,
  `destination_address` varchar(255) DEFAULT NULL,
  `contact_number` varchar(255) DEFAULT NULL,
  `status` varchar(30) DEFAULT NULL,
  `created_by` bigint DEFAULT NULL,
  `status_id` int DEFAULT NULL,
  PRIMARY KEY (`parcel_id`),
  UNIQUE KEY `tracking_number` (`tracking_number`),
  KEY `customer_id` (`customer_id`),
  KEY `article_id` (`article_id`),
  KEY `booking_branch_id` (`booking_branch_id`),
  KEY `booking_regional_id` (`booking_regional_id`),
  KEY `destination_region_id` (`destination_region_id`),
  KEY `destination_branch_id` (`destination_branch_id`),
  KEY `fk_parcel_status` (`status_id`),
  CONSTRAINT `fk_parcel_status` FOREIGN KEY (`status_id`) REFERENCES `status_master` (`status_id`),
  CONSTRAINT `parcel_ibfk_1` FOREIGN KEY (`customer_id`) REFERENCES `customer` (`customer_id`),
  CONSTRAINT `parcel_ibfk_2` FOREIGN KEY (`article_id`) REFERENCES `article` (`article_id`),
  CONSTRAINT `parcel_ibfk_3` FOREIGN KEY (`booking_branch_id`) REFERENCES `branch_office` (`branch_id`),
  CONSTRAINT `parcel_ibfk_4` FOREIGN KEY (`booking_regional_id`) REFERENCES `regional_office` (`regional_id`),
  CONSTRAINT `parcel_ibfk_5` FOREIGN KEY (`destination_region_id`) REFERENCES `regional_office` (`regional_id`),
  CONSTRAINT `parcel_ibfk_6` FOREIGN KEY (`destination_branch_id`) REFERENCES `branch_office` (`branch_id`)
) ENGINE=InnoDB AUTO_INCREMENT=95 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-06-02  2:30:14
