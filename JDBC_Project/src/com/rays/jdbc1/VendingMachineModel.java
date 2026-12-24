package com.rays.jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class VendingMachineModel {

	public int add(VendingMachineBean bean) throws SQLException {

		Connection con = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement("insert into vendingmachine values(?,?,?,?,?,?)");

			pstmt.setInt(1, bean.getId());
			pstmt.setString(2, bean.getMachineCode());
			pstmt.setString(3, bean.getMachineLocation());
			pstmt.setInt(4, bean.getTotalSlots());
			pstmt.setInt(5, bean.getAvailableProducts());
			pstmt.setString(6, bean.getMachineCode());
			int i = pstmt.executeUpdate();
			con.commit();

			System.out.println("record inserted" + i);

		} catch (Exception e) {

			System.out.println("error:" + e.getMessage());
			con.rollback();
		} finally {
			con.close();
		}
		return bean.getId();
	}

}
