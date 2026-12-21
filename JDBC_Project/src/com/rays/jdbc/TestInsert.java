package com.rays.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {

	public static void main(String[] args) throws Exception {

		// Load Driver
		Class.forName("com.mysql.cj.jdbc.Driver");

		// Make Connection To The DataBase
		Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		System.out.println("connection successfuly. --database: " + conn.getCatalog());

		// Create statement to run Queries
		Statement stmt = conn.createStatement();

		int i = stmt.executeUpdate("insert into st_user values(4, 'Ram', 'Yadav', 'pass', 'ram@gmail.com', '2002-02-03')");

		System.out.println("record insertes row affected: " + i);
	}

}
