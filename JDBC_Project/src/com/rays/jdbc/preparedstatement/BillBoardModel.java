package com.rays.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BillBoardModel {

	public int add(BillBoardBean bean) throws SQLException {

		Connection con = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement("insert into billboard values(?,?,?,?,?,?)");

			pstmt.setInt(1, bean.getId());
			pstmt.setString(2, bean.getBillboardCode());
			pstmt.setString(3, bean.getLocation());
			pstmt.setDouble(4, bean.getWidth());
			pstmt.setDouble(5, bean.getHeight());
			pstmt.setDouble(6, bean.getMonthlyRent());

			int i = pstmt.executeUpdate();
			con.commit();

		} catch (Exception e) {
			System.out.println("error" + e.getMessage());
			con.rollback();
		} finally {
			con.close();
		}
		return bean.getId();
	}

	public int update(BillBoardBean bean) throws SQLException {

		Connection con = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement("update billboard set height =? where id=? ");

			pstmt.setInt(1, bean.getId());
			pstmt.setDouble(5, bean.getHeight());

			int i = pstmt.executeUpdate();
			con.commit();

		} catch (Exception e) {
			System.out.println("error" + e.getMessage());
			con.rollback();
		} finally {
			con.close();
		}
		return bean.getId();

	}

	public void delete(int id) throws SQLException {

		Connection con = null;
		try {

			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement("delete from billboard where id = ?");
			pstmt.setInt(1, id);
			int i = pstmt.executeUpdate();
			con.commit();

		} catch (Exception e) {
			System.out.println("error:" + e.getMessage());
			con.rollback();
		} finally {
			con.close();
		}
	}

}
