package com.rays.billboard;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestBillBoard {

	public static void main(String[] args) throws SQLException {

		Connection con = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			Statement stmt = con.createStatement();

			//int i = stmt.executeUpdate("create table billboard(id int primary key,billboardCode varchar(30),location varchar(150),width double,height double,monthlyRent double)");
			
			int i = stmt.executeUpdate("insert into billboard values(1, 'BB101', 'Vijay Nagar, Indore', 20.5, 10.5, 25000),(2, 'BB102', 'Palasia, Indore', 30.0, 15.0, 35000),(3, 'BB103', 'AB Road, Indore', 25.5, 12.5, 30000),(4, 'BB104', 'Rajwada, Indore', 15.0, 10.0, 18000),(5, 'BB105', 'Bhawarkua, Indore', 40.0, 20.0, 50000),(6, 'BB106', 'Rau, Indore', 20.0, 12.0, 22000),(7, 'BB107', 'MR 10 Road, Indore', 35.0, 18.0, 42000),(8, 'BB108', 'Scheme No. 54, Indore', 25.0, 15.0, 32000),(9, 'BB109', 'Geeta Bhawan, Indore', 18.0, 10.0, 20000),(10, 'BB110', 'Airport Road, Indore', 50.0, 25.0, 65000)");
			System.out.println("data insert successfully");
			con.commit();

		} catch (Exception e) {
			System.out.println("error:" + e.getMessage());
			con.rollback();

		} finally {
			
			con.close();
		}

	}

}
