package com.rays.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MarksheetModel {

	public int add(MarksheetBean bean) throws SQLException {

		Connection conn = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("insert into marksheet values(?, ?, ?, ?, ?, ?)");

			pstmt.setInt(1, bean.getId());
			pstmt.setInt(2, bean.getRollNo());
			pstmt.setString(3, bean.getName());
			pstmt.setInt(4, bean.getPhy());
			pstmt.setInt(5, bean.getChm());
			pstmt.setInt(6, bean.getMaths());

			int i = pstmt.executeUpdate();
			conn.commit();

			System.out.println("record inserted row affected: " + i);

		} catch (Exception e) {
			System.out.println("error: " + e.getMessage());
			conn.rollback();
		} finally {
			conn.close();
		}

		return bean.getId();

	}

	public void update(MarksheetBean bean) throws SQLException {

		Connection conn = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement(
					"update marksheet set rollNo = ?, name = ?, phy = ?, chm = ?, maths = ? where id = ?");

			pstmt.setInt(1, bean.getRollNo());
			pstmt.setString(2, bean.getName());
			pstmt.setInt(3, bean.getPhy());
			pstmt.setInt(4, bean.getChm());
			pstmt.setInt(5, bean.getMaths());
			pstmt.setInt(6, bean.getId());

			int i = pstmt.executeUpdate();
			conn.commit();

			System.out.println("record updated row affected: " + i);

		} catch (Exception e) {
			System.out.println("error: " + e.getMessage());
			conn.rollback();
		} finally {
			conn.close();
		}

	}

	public void delete(int id) throws SQLException {

		Connection conn = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			conn.setAutoCommit(false);

			PreparedStatement pstmt = conn.prepareStatement("delete from marksheet where id = ?");

			pstmt.setInt(1, id);

			int i = pstmt.executeUpdate();
			conn.commit();

			System.out.println("record delete row affected: " + i);

		} catch (Exception e) {
			System.out.println("error: " + e.getMessage());
			conn.rollback();
		} finally {
			conn.close();
		}

	}

	public MarksheetBean findByPk(int id) throws SQLException {

		Connection conn = null;
		MarksheetBean bean = null;

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			PreparedStatement pstmt = conn.prepareStatement("select * from marksheet where id = ?");

			pstmt.setInt(1, id);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				bean = new MarksheetBean();
				bean.setId(rs.getInt("id"));
				bean.setRollNo(rs.getInt("rollNo"));
				bean.setName(rs.getString("name"));
				bean.setPhy(rs.getInt("phy"));
				bean.setChm(rs.getInt("chm"));
				bean.setMaths(rs.getInt("maths"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			conn.close();
		}
		return bean;
	}

	public MarksheetBean Rollno(int rollNo) throws SQLException {

		Connection con = null;
		MarksheetBean bean = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			PreparedStatement pstmt = con.prepareStatement("select * from marksheet where rollNo = ?");
			pstmt.setInt(1, rollNo);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				bean = new MarksheetBean();
				bean.setId(rs.getInt("id"));
				bean.setRollNo(rs.getInt("rollNo"));
				bean.setName(rs.getString("name"));
				bean.setPhy(rs.getInt("phy"));
				bean.setChm(rs.getInt("chm"));
				bean.setMaths(rs.getInt("maths"));

			}

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			con.close();
		}
		return bean;

	}

}
