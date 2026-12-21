package com.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnection {

	public static void main(String[] args) throws Exception {

		// Load Driver
		Class.forName("com.mysql.cj.jdbc.Driver");

		// Make Connection To The DataBase
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		System.out.println("connection successfuly. --database: " + conn.getCatalog());

		// Create statement to run Queries
		Statement stmt = conn.createStatement();

		// get ResultSet
		ResultSet rs = stmt.executeQuery("select * from st_user");

		while (rs.next()) {
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getString("first_name"));
			System.out.println(rs.getString("last_name"));
			System.out.println(rs.getString("login"));
			System.out.println(rs.getString("password"));
			System.out.println(rs.getDate("dob"));
			System.out.println("----------");
		}

	}

}
