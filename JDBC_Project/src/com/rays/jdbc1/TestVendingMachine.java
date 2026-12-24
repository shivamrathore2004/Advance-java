package com.rays.jdbc1;

import java.sql.SQLException;

public class TestVendingMachine {

	public static void main(String[] args) throws SQLException {

		VendingMachineBean vmb = new VendingMachineBean();

		vmb.setId(16);
		vmb.setMachineCode("VM0016");
		vmb.setMachineLocation("Food Court");
		vmb.setTotalSlots(30);
		vmb.setAvailableProducts(23);
		vmb.setMachineStatus("Inactive");

		VendingMachineModel vmm = new VendingMachineModel();

		int i = vmm.add(vmb);
		System.out.println("Record successfully " + i);

	}

}
