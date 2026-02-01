/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  ASUS
 * Created: Feb 1, 2026
 */

DB: MySQL
Schema name: assessment

CREATE TABLE `users` (
  `id` bigint(10) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `email` varchar(50) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `id_UNIQUE` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=latin1;

Testing Data
insert  into `users`(`id`,`name`,`email`) values 
(1,'Test1','Test1'),
(2,'Test2','Test2'),
(3,'Test3','Test3'),
(4,'Test4','Test4'),
(5,'Test5','Test5'),
(6,'Test6','Test6'),
(7,'Test7','Test7'),
(8,'Test8','Test8'),
(9,'Test9','Test9'),
(10,'Test10','Test10'),
(11,'Test11','Test11'),
(12,'Test12','Test12');
