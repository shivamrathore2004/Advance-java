package com.rays.jdbc.preparedstatement;

import java.sql.SQLException;

public class TestMarksheetModel {

	public static void main(String[] args) throws SQLException {

//		testAdd();
		// testDelete();
//	testUpdate();
		// testFindByPk();
		testRollno();

	}

	private static void testRollno() throws SQLException {
		MarksheetBean bean = new MarksheetBean();
		MarksheetModel model = new MarksheetModel();

		bean = model.Rollno(108);

		if (bean != null) {
			System.out.println("RollNo found");
			System.out.println("Id:" + bean.getId());
			System.out.println("RollNo:" + bean.getRollNo());
			System.out.println("Name:" + bean.getName());
			System.out.println("Phy:" + bean.getPhy());
			System.out.println("Chm:" + bean.getChm());
			System.out.println("Maths:" + bean.getMaths());
		} else {
			System.out.println("Rollno not found");
		}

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

	private static void testDelete() throws SQLException {

		MarksheetModel model = new MarksheetModel();
		model.delete(7);
		System.out.println("Record delete Successfully");

	}

	private static void testUpdate() throws SQLException {

		MarksheetBean bean = new MarksheetBean();
		MarksheetModel model = new MarksheetModel();

		bean.setId(6);
		bean.setRollNo(106);
		bean.setName("Rahul");
		bean.setPhy(45);
		bean.setChm(55);
		bean.setMaths(65);

		model.update(bean);
		System.out.println("Record Update Successfully");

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
