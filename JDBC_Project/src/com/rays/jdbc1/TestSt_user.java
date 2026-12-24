package com.rays.jdbc1;

import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class TestSt_user {

	public static void main(String[] args) throws ParseException, SQLException {

		St_userBean sb = new St_userBean();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		sb.setId(5);
		sb.setFirst_name("ramu");
		sb.setLast_name("kaka");
		sb.setLogin("ramu@gmail.com");
		sb.setPassword("ram1234");
		sb.setDob(sdf.parse("2009-12-20"));

		St_userModel sm = new St_userModel();

		int i = sm.add(sb);
		System.out.println("Record successfully:" + i);

	}

}
