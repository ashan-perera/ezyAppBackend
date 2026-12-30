-- MySQL Administrator dump 1.4
--
-- ------------------------------------------------------
-- Server version	5.5.50


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;


--
-- Create schema the_job
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ the_job;
USE the_job;

--
-- Table structure for table `the_job`.`add_consult`
--

DROP TABLE IF EXISTS `add_consult`;
CREATE TABLE `add_consult` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `con_id` int(11) NOT NULL,
  `cons_id` int(11) NOT NULL,
  `insert_date` varchar(100) DEFAULT NULL,
  `jobtype_id` int(11) NOT NULL,
  `user` varchar(145) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `the_job`.`add_consult`
--

/*!40000 ALTER TABLE `add_consult` DISABLE KEYS */;
INSERT INTO `add_consult` (`id`,`con_id`,`cons_id`,`insert_date`,`jobtype_id`,`user`) VALUES 
 (1,1,1,'2023-09-08',1,'admin');
/*!40000 ALTER TABLE `add_consult` ENABLE KEYS */;


--
-- Table structure for table `the_job`.`appointment`
--

DROP TABLE IF EXISTS `appointment`;
CREATE TABLE `appointment` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `apply_date` varchar(45) NOT NULL,
  `approve` int(11) NOT NULL,
  `consult_id` int(11) NOT NULL,
  `country_id` int(11) NOT NULL,
  `insert_date` varchar(45) DEFAULT NULL,
  `insert_user` varchar(345) DEFAULT NULL,
  `job_id` int(11) NOT NULL,
  `seeker_id` int(11) NOT NULL,
  `time_range` varchar(45) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `the_job`.`appointment`
--

/*!40000 ALTER TABLE `appointment` DISABLE KEYS */;
INSERT INTO `appointment` (`id`,`apply_date`,`approve`,`consult_id`,`country_id`,`insert_date`,`insert_user`,`job_id`,`seeker_id`,`time_range`) VALUES 
 (1,'2023-09-18',1,1,1,'2023-09-08','seeker',1,1,'08.00-10.00');
/*!40000 ALTER TABLE `appointment` ENABLE KEYS */;


--
-- Table structure for table `the_job`.`consultant`
--

DROP TABLE IF EXISTS `consultant`;
CREATE TABLE `consultant` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `address` varchar(445) DEFAULT NULL,
  `birthday` varchar(45) NOT NULL,
  `gender` varchar(45) DEFAULT NULL,
  `gmail` varchar(445) NOT NULL,
  `insert_date` varchar(65) DEFAULT NULL,
  `log_id` int(11) DEFAULT NULL,
  `name` varchar(345) NOT NULL,
  `nic` varchar(45) NOT NULL,
  `tp` varchar(45) DEFAULT NULL,
  `user` varchar(245) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `the_job`.`consultant`
--

/*!40000 ALTER TABLE `consultant` DISABLE KEYS */;
INSERT INTO `consultant` (`id`,`address`,`birthday`,`gender`,`gmail`,`insert_date`,`log_id`,`name`,`nic`,`tp`,`user`) VALUES 
 (1,'Matara','1956-08-08','male','praneethrangana777@gmail.com','2023-09-08',2,'Praneeth Rangana','561880286v','0766615633','admin');
/*!40000 ALTER TABLE `consultant` ENABLE KEYS */;


--
-- Table structure for table `the_job`.`country`
--

DROP TABLE IF EXISTS `country`;
CREATE TABLE `country` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(45) NOT NULL,
  `insert_date` varchar(100) DEFAULT NULL,
  `name` varchar(145) NOT NULL,
  `user` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=4 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `the_job`.`country`
--

/*!40000 ALTER TABLE `country` DISABLE KEYS */;
INSERT INTO `country` (`id`,`code`,`insert_date`,`name`,`user`) VALUES 
 (1,'SL','2023-09-08','SRI LANKA','admin'),
 (2,'USA','2023-09-08','USA','admin'),
 (3,'ENG','2023-09-08','ENGLAND','admin');
/*!40000 ALTER TABLE `country` ENABLE KEYS */;


--
-- Table structure for table `the_job`.`job_type`
--

DROP TABLE IF EXISTS `job_type`;
CREATE TABLE `job_type` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `code` varchar(45) NOT NULL,
  `insert_date` varchar(100) DEFAULT NULL,
  `job_type` varchar(245) NOT NULL,
  `user` varchar(145) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=5 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `the_job`.`job_type`
--

/*!40000 ALTER TABLE `job_type` DISABLE KEYS */;
INSERT INTO `job_type` (`id`,`code`,`insert_date`,`job_type`,`user`) VALUES 
 (1,'NUR','2023-08-25','nurse','admin'),
 (2,'ELE','2023-08-25','electrician','admin'),
 (3,'DEN','2023-08-25','dentist','admin'),
 (4,'WAI','2023-08-25','waiter','admin');
/*!40000 ALTER TABLE `job_type` ENABLE KEYS */;


--
-- Table structure for table `the_job`.`seeker`
--

DROP TABLE IF EXISTS `seeker`;
CREATE TABLE `seeker` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `address` varchar(545) DEFAULT NULL,
  `birthday` varchar(45) NOT NULL,
  `gender` varchar(45) DEFAULT NULL,
  `gmail` varchar(445) NOT NULL,
  `insert_date` varchar(45) DEFAULT NULL,
  `insert_user` varchar(345) DEFAULT NULL,
  `log_id` int(11) DEFAULT NULL,
  `name` varchar(345) NOT NULL,
  `nic` varchar(45) NOT NULL,
  `tp` varchar(45) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `the_job`.`seeker`
--

/*!40000 ALTER TABLE `seeker` DISABLE KEYS */;
INSERT INTO `seeker` (`id`,`address`,`birthday`,`gender`,`gmail`,`insert_date`,`insert_user`,`log_id`,`name`,`nic`,`tp`) VALUES 
 (1,'diggala watta,palalla,weligama','1992-07-06','male','praneethrangana76@gmail.com','2023-08-25','seeker',3,'Praneeth Rangana','921880286v','0766615633');
/*!40000 ALTER TABLE `seeker` ENABLE KEYS */;


--
-- Table structure for table `the_job`.`userlog`
--

DROP TABLE IF EXISTS `userlog`;
CREATE TABLE `userlog` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `insert_date` varchar(145) DEFAULT NULL,
  `insert_user` varchar(345) DEFAULT NULL,
  `level` int(11) NOT NULL,
  `name` varchar(345) NOT NULL,
  `password` varchar(445) NOT NULL,
  `type` varchar(45) DEFAULT NULL,
  `username` varchar(345) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=MyISAM AUTO_INCREMENT=4 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `the_job`.`userlog`
--

/*!40000 ALTER TABLE `userlog` DISABLE KEYS */;
INSERT INTO `userlog` (`id`,`insert_date`,`insert_user`,`level`,`name`,`password`,`type`,`username`) VALUES 
 (1,'2023-08-03','praneethr',1,'admin','123','admin','praneethr1'),
 (2,'2023-08-03','praneethr',5,'cons','123','cons','praneethr2'),
 (3,'2023-08-03','praneethr',10,'seeker','123','seeker','praneethr3');
/*!40000 ALTER TABLE `userlog` ENABLE KEYS */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
