package com.rays.jdbc.preparedstatement;

import java.sql.SQLException;

public class TestRepairRequest {

	public static void main(String[] args) {

		try {
			// testAdd();
			// testUpdate();
			testDelete();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	private static void testDelete() throws SQLException {

		RepairRequestModel rrm = new RepairRequestModel();
		rrm.delete(1);

	}

	private static void testUpdate() throws SQLException {
		RepairRequestBean rr = new RepairRequestBean();
		rr.setDeviceName("laptop");
		rr.setId(1);

		RepairRequestModel rrm = new RepairRequestModel();

		rrm.update(rr);

	}

	private static void testAdd() throws SQLException {
		RepairRequestBean rr = new RepairRequestBean();

		rr.setId(1);
		rr.setDeviceName("phone");
		rr.setDeviceBrand("iphone");
		rr.setProblemDescription("camera not working");
		rr.setRepairCost(5000);
		rr.setRepairStatus("done");

		RepairRequestModel rrm = new RepairRequestModel();

		int id = rrm.add(rr);
		System.out.println("reocrd inserted at id:" + id);
	}

}
