package com.rays.jdbc.preparedstatement;

public class BillBoardBean {

	private int id;
	private String billboardCode;
	private String location;
	private double width;
	private double height;
	private double monthlyRent;

	public void setId(int id) {
		this.id = id;

	}

	public int getId() {
		return id;
	}

	public String getBillboardCode() {
		return billboardCode;
	}

	public void setBillboardCode(String billboardCode) {
		this.billboardCode = billboardCode;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public double getWidth() {
		return width;
	}

	public void setWidth(double width) {
		this.width = width;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public double getMonthlyRent() {
		return monthlyRent;
	}

	public void setMonthlyRent(double monthlyRent) {
		this.monthlyRent = monthlyRent;
	}
	
	
	
	
	
	
	

}
