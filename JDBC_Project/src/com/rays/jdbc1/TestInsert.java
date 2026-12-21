package com.rays.jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class TestInsert {

	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection cnn = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");
		System.out.println("connection successfuly. --database: " + cnn.getCatalog());
		Statement stmt = cnn.createStatement();

		int i = stmt.executeUpdate("insert into employee values(4,'Tarun',22000,2)");

		System.out.println("record inserted row affected " + i);
		

	}

}
