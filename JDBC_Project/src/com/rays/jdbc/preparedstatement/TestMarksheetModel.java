package com.rays.jdbc.preparedstatement;

import java.sql.SQLException;

public class TestMarksheetModel {

	public static void main(String[] args) throws SQLException {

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

}
