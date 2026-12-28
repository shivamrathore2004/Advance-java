package com.rays.jdbc.preparedstatement;

import java.sql.SQLException;

public class TestBillBoard {
	public static void main(String[] args) throws SQLException {

		BillBoardModel model = new BillBoardModel();

		model.delete(11);

		System.out.println("id deleted successfully");
	}

}
