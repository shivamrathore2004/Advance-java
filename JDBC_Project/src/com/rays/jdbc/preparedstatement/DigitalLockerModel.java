package com.rays.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DigitalLockerModel {

	public int add(DigitalLockerBean bean) throws SQLException {

		Connection con = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement("insert into digitallocker values(?,?,?,?,?,?)");
			pstmt.setInt(1, bean.getId());
			pstmt.setString(2, bean.getLockerCode());
			pstmt.setString(3, bean.getLockerSize());
			pstmt.setString(4, bean.getBranchName());
			pstmt.setDouble(5, bean.getMonthlyRent());
			pstmt.setString(6, bean.getLockerStatus());

			int i = pstmt.executeUpdate();
			System.out.println("Data inserted row Affected " + i);
			con.commit();

		} catch (Exception e) {
			e.printStackTrace();
			con.rollback();
		} finally {
			con.close();
		}
		return bean.getId();

	}

	public void update(DigitalLockerBean bean) throws SQLException {

		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement(
					"update digitallocker set lockerCode = ? , lockerSize = ?,branchName = ?,monthlyRent = ?,lockerStatus = ? where id = ? ");
			pstmt.setString(1, bean.getLockerCode());
			pstmt.setString(2, bean.getLockerSize());
			pstmt.setString(3, bean.getBranchName());
			pstmt.setDouble(4, bean.getMonthlyRent());
			pstmt.setString(5, bean.getLockerStatus());
			pstmt.setInt(6, bean.getId());

			int i = pstmt.executeUpdate();
			System.out.println("Record Updated row Affected " + i);
			con.commit();

		} catch (Exception e) {
			e.printStackTrace();
			con.rollback();
		} finally {
			con.close();
		}

	}

	public void delete(int id) throws Exception {

		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement("delete from digitallocker where id = ?");

			pstmt.setInt(1, id);

			int i = pstmt.executeUpdate();
			System.out.println("Record delete Succesfully" + i);
			con.commit();

		} catch (Exception e) {
			e.printStackTrace();
			con.rollback();

		} finally {
			con.close();
		}

	}

	public DigitalLockerBean findByPk(int id) throws SQLException {

		Connection con = null;
		DigitalLockerBean bean = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			PreparedStatement pstmt = con.prepareStatement("select *  from digitallocker where id = ?");

			pstmt.setInt(1, id);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				bean = new DigitalLockerBean();
				bean.setId(rs.getInt("id"));
				bean.setLockerCode(rs.getString("lockerCode"));
				bean.setLockerSize(rs.getString("lockerSize"));
				bean.setBranchName(rs.getString("branchName"));
				bean.setMonthlyRent(rs.getDouble("monthlyRent"));
				bean.setLockerStatus(rs.getString("lockerStatus"));

			}

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			con.close();
		}
		return bean;

	}

}
