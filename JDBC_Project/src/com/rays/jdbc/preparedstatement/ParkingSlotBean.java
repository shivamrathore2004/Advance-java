package com.rays.jdbc.preparedstatement;

public class ParkingSlotBean {

	private int id;
	private String slotNumber;
	private String vehicleType;
	private int parkingFloor;
	private double hourlyRate;
	private String availabilityStatus;

	public void setId(int id) {
		this.id = id;
	}

	public int getId() {
		return id;
	}

	public String getSlotNumber() {
		return slotNumber;
	}

	public void setSlotNumber(String slotNumber) {
		this.slotNumber = slotNumber;
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}

	public int getParkingFloor() {
		return parkingFloor;
	}

	public void setParkingFloor(int parkingFloor) {
		this.parkingFloor = parkingFloor;
	}

	public double getHourlyRate() {
		return hourlyRate;
	}

	public void setHourlyRate(double hourlyRate) {
		this.hourlyRate = hourlyRate;
	}

	public String getAvailabilityStatus() {
		return availabilityStatus;
	}

	public void setAvailabilityStatus(String availabilityStatus) {
		this.availabilityStatus = availabilityStatus;
	}
	
	

}
