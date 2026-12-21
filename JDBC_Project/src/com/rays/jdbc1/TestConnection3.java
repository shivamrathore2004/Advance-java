package com.rays.jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnection3 {
	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection cnn = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo", "root", "root");

		System.out.println("Connection Succesfull " + cnn.getCatalog());

		Statement stmt = cnn.createStatement();

		ResultSet rs = stmt.executeQuery("select * from department");

		while (rs.next()) {
			System.out.println(rs.getInt("id"));
			System.out.println(rs.getString("dept_name"));

		}

	}

}
