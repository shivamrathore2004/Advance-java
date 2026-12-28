package com.rays.jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class TestRepairRequest {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		Connection con = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement(
					"create table repairRequest(id int primary key,deviceName varchar(100),deviceBrand varchar(50),problemDescription varchar(255),repairCost double,repairStatus varchar(30))");

			int i = pstmt.executeUpdate();

			System.out.println("table created successfully");
			con.commit();

		} catch (Exception e) {
			System.out.println("error:" + e.getMessage());
			con.rollback();

		} finally {
			con.close();
		}
	}
}
