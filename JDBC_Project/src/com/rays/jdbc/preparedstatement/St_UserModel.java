package com.rays.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class St_UserModel {

	public int add(St_UserBean bean) throws SQLException {

		Connection con = null;

		St_UserBean existBean = findbylogin(bean.getLogin());

		if (existBean != null) {
			throw new RuntimeException("log in already exist");
		}

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement("insert into st_user values(?,?,?,?,?,?)");

			pstmt.setInt(1, bean.getId());
			pstmt.setString(2, bean.getFirst_name());
			pstmt.setString(3, bean.getLast_name());
			pstmt.setString(4, bean.getLogin());
			pstmt.setString(5, bean.getPassword());
			pstmt.setDate(6, new Date(bean.getDob().getTime()));

			int i = pstmt.executeUpdate();
			System.out.println("record inserted row affected" + i);
			con.commit();

		} catch (Exception e) {
			e.printStackTrace();
			con.rollback();

		} finally {
			con.close();
		}
		return bean.getId();

	}

	public void update(St_UserBean bean) throws SQLException {

		Connection con = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement(
					"update st_user set first_name = ?,last_name = ?,login = ?, password=?,dob=? where id = ?");
			pstmt.setString(1, bean.getFirst_name());
			pstmt.setString(2, bean.getLast_name());
			pstmt.setString(3, bean.getLogin());
			pstmt.setString(4, bean.getPassword());
			pstmt.setDate(5, new Date(bean.getDob().getTime()));
			pstmt.setInt(6, bean.getId());

			int i = pstmt.executeUpdate();
			System.out.println("Record updated row affected " + i);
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

			PreparedStatement pstmt = con.prepareStatement("delete from st_user where id = ?");

			pstmt.setInt(1, id);
			int i = pstmt.executeUpdate();
			System.out.println("record deleted row affected " + i);
			con.commit();

		} catch (Exception e) {
			e.printStackTrace();
			con.rollback();

		} finally {
			con.close();
		}

	}

	public St_UserBean findByPk(int id) throws SQLException {

		Connection con = null;
		St_UserBean bean = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			PreparedStatement pstmt = con.prepareStatement("select * from st_user where id = ?");
			pstmt.setInt(1, id);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {

				bean = new St_UserBean();
				bean.setId(rs.getInt("id"));
				bean.setFirst_name(rs.getString("first_name"));
				bean.setLast_name(rs.getString("last_name"));
				bean.setLogin(rs.getString("login"));
				bean.setPassword(rs.getString("password"));
				bean.setDob(rs.getDate("dob"));

			}

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			con.close();
		}
		return bean;
	}

	public St_UserBean authenticate(String login, String password) throws SQLException {

		St_UserBean bean = null;
		bean = findbylogin(login);

		if (bean != null && bean.getPassword().equals(password)) {
			return bean;
		}

		return null;
	}

	public St_UserBean findbylogin(String login) throws SQLException {
		Connection con = null;
		St_UserBean bean = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			PreparedStatement pstmt = con.prepareStatement("select * from st_user where login = ?");
			pstmt.setString(1, login);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				bean = new St_UserBean();
				bean.setId(rs.getInt("id"));
				bean.setFirst_name(rs.getString("first_name"));
				bean.setLast_name(rs.getString("last_name"));
				bean.setLogin(rs.getString("login"));
				bean.setPassword(rs.getString("password"));
				bean.setDob(rs.getDate("dob"));
			}

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			con.close();
		}
		return bean;

	}

}
