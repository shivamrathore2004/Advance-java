package com.rays.vendingmachine;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class VendingMachine {
	public static void main(String[] args) throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

		System.out.println(con.getCatalog());

		Statement stmt = con.createStatement();

		ResultSet rs = stmt.executeQuery("select * from vendingmachine");

		while (rs.next()) {

			System.out.println(rs.getInt("id"));
			System.out.println("Machine code:"+ rs.getString("machineCode"));
			System.out.println("Machine location:"+ rs.getString("machineLocation"));
			System.out.println("Total slot:"+ rs.getInt("totalSlots"));
			System.out.println("Available products:"+ rs.getInt("availableProducts"));
			System.out.println("Machine Status:"+ rs.getString("machineStatus"));
			System.out.println("---------------------");

		}

	}

}
