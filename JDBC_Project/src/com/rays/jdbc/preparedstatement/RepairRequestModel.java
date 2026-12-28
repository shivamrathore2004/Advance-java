package com.rays.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RepairRequestModel {

	public int add(RepairRequestBean bean) throws SQLException {

		Connection con = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement("insert into repairrequest values(?,?,?,?,?,?)");

			pstmt.setInt(1, bean.getId());
			pstmt.setString(2, bean.getDeviceName());
			pstmt.setString(3, bean.getDeviceBrand());
			pstmt.setString(4, bean.getProblemDescription());
			pstmt.setDouble(5, bean.getRepairCost());
			pstmt.setString(6, bean.getRepairStatus());

			int i = pstmt.executeUpdate();

			System.out.println("record inserted successfully" + i);
			con.commit();

		} catch (Exception e) {
			System.out.println("error:" + e.getMessage());
			con.rollback();

		} finally {
			con.close();
		}
		return bean.getId();

	}

	public void update(RepairRequestBean bean) throws SQLException {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement("update repairrequest set deviceName = ? where id=?");

			pstmt.setString(1, bean.getDeviceName());
			pstmt.setInt(2, bean.getId());

			int i = pstmt.executeUpdate();
			System.out.println("record updated Successfully" + i);
			con.commit();

		} catch (Exception e) {
			e.printStackTrace();
			con.rollback();
		} finally {
			con.close();
		}
	}

	public void delete(int id) throws SQLException {

		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement("delete from repairrequest where id = ?");
			pstmt.setInt(1, id);

			int i = pstmt.executeUpdate();
			System.out.println("record delete successfully" + i);
			con.commit();

		} catch (Exception e) {
			System.out.println(e.getMessage());
			con.rollback();
		} finally {
			con.close();
		}
	}
}