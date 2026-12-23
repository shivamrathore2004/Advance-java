package com.rays.jdbc.transaction;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

// Transaction handling is a set of SQL committed(saved) together and rollback(revert) together.

public class TestTransactionHandling {

	public static void main(String[] args) throws SQLException {

		Connection conn = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			conn.setAutoCommit(false);

			Statement stmt = conn.createStatement();

			int i = stmt.executeUpdate(
					"insert into st_user values(5, 'Daksh', 'Akodiya', 'daksh@gmail.com', 'daksh123', '2005-05-05')"); // SQL1
			i = stmt.executeUpdate(
					"insert into st_user values(6, 'Karan', 'Yadav', 'karan@gmail.com', 'karan123', '2005-05-05')"); // SQL2
			i = stmt.executeUpdate(
					"insert into st_user values(6, 'Ramesh', 'Kumar', 'ramesh@gmail.com', 'ramesh123', '2005-05-05')"); // SQL3

			conn.commit();

			System.out.println("record inserted");

		} catch (Exception e) {
			System.out.println("error: " + e.getMessage());
			conn.rollback();
		} finally {
			conn.close();
		}

	}

}
