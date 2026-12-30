package com.rays.jdbc.preparedstatement;

import java.sql.SQLException;

public class TestParkingSlot {
	public static void main(String[] args) throws Exception {

//		testadd();
		// testupdate();
//		testdelete();
		testfindByPk();

	}

	private static void testfindByPk() throws Exception {

		ParkingSlotBean bean = new ParkingSlotBean();
		ParkingSlotModel model = new ParkingSlotModel();

		bean = model.findByPk(10);

		if (bean != null) {

			System.out.println(bean.getId());
			System.out.println(bean.getSlotNumber());
			System.out.println(bean.getVehicleType());
			System.out.println(bean.getParkingFloor());
			System.out.println(bean.getHourlyRate());
			System.out.println(bean.getAvailabilityStatus());

		}

	}

	private static void testdelete() throws SQLException {
		ParkingSlotModel model = new ParkingSlotModel();
		model.delete(18);

	}

	private static void testupdate() throws SQLException {
		ParkingSlotBean bean = new ParkingSlotBean();
		bean.setId(9);
		bean.setHourlyRate(40);

		ParkingSlotModel model = new ParkingSlotModel();
		model.update(bean);
		System.out.println("Update method executed");
	}

	private static void testadd() throws SQLException {
		ParkingSlotBean bean = new ParkingSlotBean();

		bean.setId(18);
		bean.setSlotNumber("C7");
		bean.setVehicleType("FourWheeler");
		bean.setParkingFloor(3);
		bean.setHourlyRate(60);
		bean.setAvailabilityStatus("Occupied");

		ParkingSlotModel model = new ParkingSlotModel();

		int id = model.add(bean);
		System.out.println("record inserted at id" + id);

	}

}
