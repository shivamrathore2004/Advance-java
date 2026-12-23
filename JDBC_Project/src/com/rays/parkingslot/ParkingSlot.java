package com.rays.parkingslot;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ParkingSlot {

	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		System.out.println("Connection Successfull:" + con.getCatalog());

		Statement stmt = con.createStatement();

		// stmt.executeUpdate("create table parkingslot(id int primary key,slotNumber
		// varchar(20),vehicleType varchar(30),parkingFloor int,hourlyRate
		// double,availabilityStatus varchar(45))");
		// stmt.executeUpdate("insert into parkingslot
		// values(2,'B1','FourWheeler',1,50.5,'Occupied'),(3,'A3','TwoWheeler',2,30.5,'Occupied'),(4,'C1','FourWheeler',3,60.0,'Available'),(5,'B2','TwoWheeler',1,25.0,'Available'),(6,'D1','FourWheeler',2,55.0,'Occupied'),(7,'A4','TwoWheeler',3,35.0,'Available'),(8,'C2','FourWheeler',1,45.0,'Occupied'),(9,'B3','TwoWheeler',2,30.0,'Available'),(10,'D2','FourWheeler',3,65.0,'Available'),(11,'A5','TwoWheeler',1,25.0,'Occupied'),(12,'C3','FourWheeler',2,50.0,'Available'),(13,'B4','TwoWheeler',3,35.0,'Occupied'),(14,'D3','FourWheeler',1,55.0,'Available'),(15,'A6','TwoWheeler',2,30.0,'Occupied')");

		ResultSet rs = stmt.executeQuery("select * from parkingslot");

		while (rs.next()) {
			
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getString("slotNumber"));
			System.out.println(rs.getString("vehicleType"));

		}

	}

}
