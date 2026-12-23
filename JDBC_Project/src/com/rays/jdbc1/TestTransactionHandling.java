package com.rays.jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestTransactionHandling {

	public static void main(String[] args) throws SQLException {

		Connection con = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			con.setAutoCommit(false);

			Statement stmt = con.createStatement();

			int i = stmt.executeUpdate("insert into parkingslot values(16,'E5','twowheeler',3,55,'Available') ");

			i = stmt.executeUpdate("insert into parkingslot values(17,'E6','Fourwheeler',3,55,'Available')");

			con.commit();
			System.out.println("record inserted");

		} catch (Exception e) {

			System.out.println("error:" + e.getMessage());
			con.rollback();

		} finally {

			con.close();

		}

	}

}
