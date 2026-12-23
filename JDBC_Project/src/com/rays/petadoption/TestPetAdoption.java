package com.rays.petadoption;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestPetAdoption {

	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		System.out.println("Connection Successfully" + con.getCatalog());

		Statement stmt = con.createStatement();

		ResultSet rs = stmt.executeQuery("select * from petadoption");

		while (rs.next()) {
			System.out.println(rs.getString("petname"));
		}

	}

}
