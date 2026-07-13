-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: onlineexam_db
-- ------------------------------------------------------
-- Server version	8.0.44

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
-- Table structure for table `questions`
--

DROP TABLE IF EXISTS `questions`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `questions` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `correct_answer` varchar(255) NOT NULL,
  `difficulty` varchar(255) NOT NULL,
  `marks` int NOT NULL,
  `optiona` varchar(255) NOT NULL,
  `optionb` varchar(255) NOT NULL,
  `optionc` varchar(255) NOT NULL,
  `optiond` varchar(255) NOT NULL,
  `question` varchar(500) NOT NULL,
  `subject_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FKo0h0rn8bxifrxmq1d8ipiyqv5` (`subject_id`),
  CONSTRAINT `FKo0h0rn8bxifrxmq1d8ipiyqv5` FOREIGN KEY (`subject_id`) REFERENCES `subjects` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=47 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `questions`
--

LOCK TABLES `questions` WRITE;
/*!40000 ALTER TABLE `questions` DISABLE KEYS */;
INSERT INTO `questions` VALUES (3,'C','Easy',2,'2','3','13','5','What is 5+8=',3),(4,'C','Easy',2,'2','3','4','5','What is 2 + 2?',3),(6,'D','Easy',5,'2','3','13','10','what is 5+5=',3),(7,'A','EASY',1,'Structured Query Language','Simple Query Language','System Query Logic','Standard Quick Language','What does SQL stand for?',2),(8,'B','EASY',1,'MAKE DATABASE','CREATE DATABASE','NEW DATABASE','ADD DATABASE','Which SQL command is used to create a database?',2),(9,'C','EASY',1,'REMOVE','DROP','DELETE','CLEAR','Which command is used to delete records from a table?',2),(10,'B','EASY',1,'UPDATE','ALTER','CHANGE','MODIFY DATA','Which SQL command modifies table structure?',2),(11,'C','EASY',1,'NOT NULL','CHECK','UNIQUE','DEFAULT','Which constraint prevents duplicate values?',2),(12,'B','EASY',1,'Foreign Key','Primary Key','Index Key','Normal Key','Which constraint uniquely identifies a row?',2),(13,'A','EASY',1,'DISTINCT','UNIQUE','REMOVE','FILTER','Which SQL keyword removes duplicate rows?',2),(14,'C','EASY',1,'DELETE TABLE','REMOVE TABLE','DROP TABLE','CLEAR TABLE','Which command removes an entire table?',2),(15,'A','EASY',1,'LIKE','MATCH','FIND','SEARCH','Which operator is used for pattern matching?',2),(16,'B','EASY',1,'ORDER BY','GROUP BY','WHERE','JOIN','Which SQL clause groups records?',2),(17,'C','EASY',1,'MIN()','AVG()','MAX()','COUNT()','Which function returns highest value?',2),(18,'B','EASY',1,'SUM()','AVG()','TOTAL()','COUNT()','Which function calculates average value?',2),(19,'C','EASY',1,'CHANGE','MODIFY','UPDATE','SETDATA','Which SQL statement is used to update data?',2),(20,'A','EASY',1,'SELECT *','SHOW ALL','GET DATA','DISPLAY','Which command gives all records from table?',2),(21,'C','EASY',1,'GROUP BY','WHERE','ORDER BY','HAVING','Which SQL clause sorts records ascending or descending?',2),(22,'C','EASY',1,'LEFT JOIN','RIGHT JOIN','INNER JOIN','FULL JOIN','Which join returns matching records from both tables?',2),(23,'B','EASY',1,'WHERE','HAVING','ORDER','SORT','Which keyword is used with aggregate functions conditions?',2),(24,'C','EASY',1,'CREATE','ALTER','INSERT','DROP','Which SQL command is DML?',2),(25,'C','EASY',1,'UPDATE','DELETE','CREATE','SELECT','Which SQL command is DDL?',2),(26,'B','EASY',1,'#','*','%','&','Which symbol is used to select all columns?',2),(27,'B','EASY',1,'Microsoft','Sun Microsystems','Google','IBM','Which company developed Java?',3),(28,'A','EASY',1,'James Gosling','Dennis Ritchie','Bjarne Stroustrup','Guido van Rossum','Who is known as the father of Java?',3),(29,'B','EASY',1,'this','extends','import','package','Which keyword is used for inheritance in Java?',3),(30,'C','EASY',1,'start()','run()','main()','init()','Which method is the starting point of Java application?',3),(31,'C','EASY',1,'int','char','boolean','float','Which data type stores true or false?',3),(32,'B','EASY',1,'class','new','object','create','Which keyword is used to create an object?',3),(33,'C','EASY',1,'Inheritance','Polymorphism','Encapsulation','Abstraction','Which OOP concept hides internal data?',3),(34,'B','EASY',1,'Inheritance','Polymorphism','Compilation','Package','Which concept allows many forms in Java?',3),(35,'B','EASY',1,'static','final','public','void','Which keyword prevents method overriding?',3),(36,'C','EASY',1,'int','float','String','boolean','Which is not a Java primitive data type?',3),(37,'B','EASY',1,'java.io','java.util','java.sql','java.net','Which package contains Scanner class?',3),(38,'A','EASY',1,'try-catch','if-else','switch','loop','Which block handles exceptions?',3),(39,'B','EASY',1,'IOException','NullPointerException','SQLException','FileException','Which exception occurs when accessing null object?',3),(40,'C','EASY',1,'List','ArrayList','Set','Vector','Which collection does not allow duplicate elements?',3),(41,'B','EASY',1,'Map','List','Set','Queue','Which interface is implemented by ArrayList?',3),(42,'C','EASY',1,'.java','.exe','.class','.txt','What is the extension of Java bytecode file?',3),(43,'A','EASY',1,'Java Virtual Machine','Java Variable Method','Joint Virtual Machine','Java Verified Mode','JVM stands for?',3),(44,'B','EASY',1,'java','javac','run','execute','Which command compiles Java program?',3),(45,'B','EASY',1,'super','this','final','static','Which keyword refers to current object?',3),(46,'B','EASY',1,'extends','implements','interface','import','Which keyword is used to implement interface?',3);
/*!40000 ALTER TABLE `questions` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-07-13 13:12:10
