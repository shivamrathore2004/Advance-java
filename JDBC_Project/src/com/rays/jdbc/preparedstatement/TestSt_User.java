package com.rays.jdbc.preparedstatement;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestSt_User {

	public static void main(String[] args) throws ParseException, SQLException {

		// testadd();
		 testupdate();
		// testdelete();
		// testfindByPk();
//		 testauthenticate();
//		testlogin();

	}

	private static void testlogin() throws SQLException {

		St_UserModel model = new St_UserModel();
		St_UserBean bean = new St_UserBean();
		bean = model.findbylogin("rahul@gmail.com");

		if (bean != null) {
			System.out.println("login id found");

			System.out.println("Id = " + bean.getId());
			System.out.println("First Name =" + bean.getFirst_name());
			System.out.println("last name=" + bean.getLast_name());
			System.out.println("Dob = " + bean.getDob());
		} else {
			System.out.println("invalid log in id");
		}

	}

	private static void testauthenticate() throws SQLException {

		St_UserModel model = new St_UserModel();
		St_UserBean bean = model.authenticate("vikas@gmail.com", "vikas123");

		if (bean != null) {

			System.out.println("Login Successfully");

			System.out.println("ID = " + bean.getId());
			System.out.println("First Name = " + bean.getFirst_name());
			System.out.println("Last Name = " + bean.getLast_name());
			System.out.println("dob = " + bean.getDob());
		} else {
			System.out.println("invalid user or password ");
		}

	}

	private static void testfindByPk() throws SQLException {

		St_UserBean bean = new St_UserBean();
		St_UserModel model = new St_UserModel();

		bean = model.findByPk(8);
		if (bean != null) {

			System.out.println(bean.getId());
			System.out.println(bean.getFirst_name());
			System.out.println(bean.getLast_name());
			System.out.println(bean.getLogin());
			System.out.println(bean.getPassword());
			System.out.println(bean.getDob());

		} else {
			System.out.println("Record not found");
		}

	}

	private static void testdelete() throws SQLException {

		St_UserModel model = new St_UserModel();
		model.delete(11);
		System.out.println("record delete successfully");

	}

	private static void testupdate() throws ParseException, SQLException {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		St_UserBean bean = new St_UserBean();
		St_UserModel model = new St_UserModel();

		bean = model.findByPk(5);

		bean.setFirst_name("Salman");

		model.update(bean);
		System.out.println("update executed");

	}

	private static void testadd() throws ParseException, SQLException {

		St_UserBean bean = new St_UserBean();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		bean.setId(11);
		bean.setFirst_name("suresh");
		bean.setLast_name("joshi");
		bean.setLogin("suresh@gmail.com");
		bean.setPassword("suresh123");
		bean.setDob(sdf.parse("2003-12-20"));

		St_UserModel model = new St_UserModel();
		int id = model.add(bean);
		System.out.println("Record inserted at id " + id);

	}

}
