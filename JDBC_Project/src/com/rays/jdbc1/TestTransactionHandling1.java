package com.rays.jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestTransactionHandling1 {

	public static void main(String[] args) throws SQLException {

		Connection con = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			con.setAutoCommit(false);

			Statement stmt = con.createStatement();

			// int i = stmt.executeUpdate("insert into marksheet
			// values(16,116,'Jayesh',78,67,54)");

			// System.out.println("Insert succesfully");

			ResultSet rs = stmt.executeQuery("select * from marksheet where id =4");
			while (rs.next()) {
             System.out.println(rs.getInt("id"));
             System.out.println(rs.getString("rollNo"));
			}

			con.commit();

		} catch (Exception e) {
			System.out.println("error" + e.getMessage());
			con.rollback();
		} finally {
			con.close();
		}

	}

}
