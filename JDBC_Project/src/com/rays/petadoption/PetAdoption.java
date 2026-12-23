package com.rays.petadoption;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class PetAdoption {

	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		Statement stmt = con.createStatement();

		//int i = stmt.executeUpdate("insert into petadoption values(4,'Ronny','Dog','Hound',6)");

		//System.out.println("record inserted row affected " + i);
		
		ResultSet rs = stmt.executeQuery("select * from petadoption");
		
		while (rs.next()) {
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getString("petname"));
			System.out.println(rs.getString("pettype"));
			System.out.println(rs.getString("breed"));
			System.out.println(rs.getInt("age"));
			System.out.println("---------------");
		}
		
		

	}

}
