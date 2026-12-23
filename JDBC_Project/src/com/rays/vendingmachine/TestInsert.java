package com.rays.vendingmachine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestInsert {

	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		System.out.println("Connection Successfully " + con.getCatalog());

		Statement stmt = con.createStatement();

		// stmt.executeUpdate("create table vendingmachine(id int primary
		// key,machineCode varchar(30),machineLocation varchar(150),totalSlots
		// int,availableProducts int,machineStatus varchar(30))");

		// stmt.executeUpdate("insert into vendingmachine values (1,'VM001','Ground
		// Floor',20,15,'Active'),(2,'VM002','First
		// Floor',25,18,'Active'),(3,'VM003','Second
		// Floor',30,0,'Inactive'),(4,'VM004','Main
		// Entrance',20,10,'Active'),(5,'VM005','Food
		// Court',35,25,'Active'),(6,'VM006','Parking
		// Area',15,8,'Active'),(7,'VM007','Reception
		// Area',20,5,'Maintenance'),(8,'VM008','Library',25,20,'Active'),(9,'VM009','Computer
		// Lab',30,12,'Active'),(10,'VM010','Cafeteria',40,30,'Active'),(11,'VM011','Office
		// Area',20,0,'Inactive'),(12,'VM012','Hostel Block
		// A',25,15,'Active'),(13,'VM013','Hostel Block
		// B',30,22,'Active'),(14,'VM014','Auditorium',15,7,'Maintenance'),(15,'VM015','Hospital
		// Lobby',35,28,'Active')");

		ResultSet rs = stmt.executeQuery("select * from vendingmachine where machineStatus = 'Active'");
		
		while (rs.next()) {
			System.out.println(rs.getInt("id"));
			//System.out.println(rs.getString("machineCode"));
		System.out.println(rs.getString("machineLocation"));
		}

		

	}

}
