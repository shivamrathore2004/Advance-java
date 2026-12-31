package com.rays.jdbc.preparedstatement;

import java.sql.SQLException;

public class TestDigitalLocker {
	public static void main(String[] args) throws Exception {

//		testadd();
//		testupdate();
//		testdelete();
		testfindByPk();
	}

	private static void testfindByPk() throws SQLException {

		DigitalLockerBean bean = new DigitalLockerBean();
		DigitalLockerModel model = new DigitalLockerModel();

		bean = model.findByPk(9);

		if (bean != null) {

			System.out.println(bean.getId());
			System.out.println(bean.getLockerCode());
			System.out.println(bean.getLockerSize());
			System.out.println(bean.getBranchName());
			System.out.println(bean.getMonthlyRent());
			System.out.println(bean.getLockerStatus());

		} else {
			System.out.println("Record not found");
		}

	}

	private static void testdelete() throws Exception {

		DigitalLockerBean bean = new DigitalLockerBean();
		DigitalLockerModel model = new DigitalLockerModel();

		model.delete(10);

	}

	private static void testupdate() throws SQLException {

		DigitalLockerBean bean = new DigitalLockerBean();
		DigitalLockerModel model = new DigitalLockerModel();

		bean.setId(5);
		bean.setLockerCode("L005");
		bean.setLockerSize("Small");
		bean.setBranchName("Indore");
		bean.setMonthlyRent(500);
		bean.setLockerStatus("Available");

		model.update(bean);
		System.out.println("Data Update Successfully");

	}

	private static void testadd() throws SQLException {

		DigitalLockerBean bean = new DigitalLockerBean();
		DigitalLockerModel model = new DigitalLockerModel();

		bean.setId(1);
		bean.setLockerCode("L001");
		bean.setLockerSize("Small");
		bean.setBranchName("Indore");
		bean.setMonthlyRent(500);
		bean.setLockerStatus("Available");

		int id = model.add(bean);
		System.out.println("Record inserted at row " + id);

	}

}
