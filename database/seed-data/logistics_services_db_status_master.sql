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
-- Dumping data for table `status_master`
--

LOCK TABLES `status_master` WRITE;
/*!40000 ALTER TABLE `status_master` DISABLE KEYS */;
INSERT INTO `status_master` VALUES (1,'BOOKED','Parcel booked','BOOKING',1,1),(2,'IN_TRANSIT_TO_REGIONAL','Parcel dispatched from branch to origin regional office','BRANCH',2,1),(3,'ARRIVED_AT_REGIONAL','Parcel arrived at origin regional office','REGIONAL',3,1),(4,'IN_TRANSIT_TO_DESTINATION_REGION','Parcel dispatched from origin regional office to destination regional office','TRANSIT',4,1),(5,'ARRIVED_AT_DESTINATION_REGION','Parcel arrived at destination regional office','REGIONAL',5,1),(6,'IN_TRANSIT_TO_BRANCH','Parcel dispatched from destination regional office to destination branch','BRANCH',6,1),(7,'ARRIVED_AT_BRANCH','Parcel arrived at destination branch office','DELIVERY',7,1),(8,'OUT_FOR_DELIVERY','Parcel out for delivery to customer','DELIVERY',8,1),(9,'DELIVERED','Parcel delivered successfully','DELIVERY',9,1),(10,'IN_TRANSIT_DOOR_DELIVERY','Parcel dispatched in local delivery vehicle - door delivery','EXCEPTION',10,1),(11,'NEWTEST','Parcel TEST','BOOKING',11,1);
/*!40000 ALTER TABLE `status_master` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-06-02  2:41:19
