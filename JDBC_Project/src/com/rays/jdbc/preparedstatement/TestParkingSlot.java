package com.rays.jdbc.preparedstatement;

import java.sql.SQLException;

public class TestParkingSlot {
	public static void main(String[] args) throws SQLException {

		// add();
		// update();
		delete();
	}

	private static void delete() throws SQLException {
		ParkingSlotModel model = new ParkingSlotModel();
		model.delete(18);

	}

	private static void update() throws SQLException {
		ParkingSlotBean bean = new ParkingSlotBean();
		bean.setId(9);
		bean.setHourlyRate(40);

		ParkingSlotModel model = new ParkingSlotModel();
		model.update(bean);
		System.out.println("Update method executed");
	}

	private static void add() throws SQLException {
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
