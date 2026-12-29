package com.rays.jdbc.preparedstatement;

import java.sql.SQLException;

public class TestMarksheetModel {

	public static void main(String[] args) throws SQLException {

//		testAdd();
//		testDelete();
//		testUpdate();
		testFindByPk();

	}

	private static void testAdd() throws SQLException {
		MarksheetBean bean = new MarksheetBean();

		bean.setId(17);
		bean.setRollNo(117);
		bean.setName("Scout");
		bean.setPhy(33);
		bean.setChm(33);
		bean.setMaths(33);

		MarksheetModel model = new MarksheetModel();

		int id = model.add(bean);
		System.out.println("reocrd inserted at id: " + id);

	}

	private static void testDelete() {
		// TODO Auto-generated method stub

	}

	private static void testUpdate() {
		// TODO Auto-generated method stub

	}

	private static void testFindByPk() throws SQLException {

		MarksheetBean bean = new MarksheetBean();
		MarksheetModel model = new MarksheetModel();

		bean = model.findByPk(60);

		if (bean != null) {
			System.out.println(bean.getId());
			System.out.println(bean.getRollNo());
			System.out.println(bean.getName());
			System.out.println(bean.getPhy());
			System.out.println(bean.getChm());
			System.out.println(bean.getMaths());
		} else {
			System.out.println("record not found");
		}

	}

}
