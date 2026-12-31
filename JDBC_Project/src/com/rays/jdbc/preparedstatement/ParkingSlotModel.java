package com.rays.jdbc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ParkingSlotModel {

	public int add(ParkingSlotBean bean) throws SQLException {

		Connection con = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement("insert into parkingslot values(?,?,?,?,?,?)");
			pstmt.setInt(1, bean.getId());
			pstmt.setString(2, bean.getSlotNumber());
			pstmt.setString(3, bean.getVehicleType());
			pstmt.setInt(4, bean.getParkingFloor());
			pstmt.setDouble(5, bean.getHourlyRate());
			pstmt.setString(6, bean.getAvailabilityStatus());

			int i = pstmt.executeUpdate();
			System.out.println("Records updated: " + i);
			con.commit();

		} catch (Exception e) {
			System.out.println("error:" + e.getMessage());
			con.rollback();
		} finally {
			con.close();
		}
		return bean.getId();
	}

	public void update(ParkingSlotBean bean) throws SQLException {
		Connection con = null;
		try {

			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement("update parkingslot set hourlyRate = ? where id =?");

			pstmt.setDouble(1, bean.getHourlyRate());
			pstmt.setInt(2, bean.getId());
			int i = pstmt.executeUpdate();
			System.out.println("Total records updated: " + i);

			con.commit();

		} catch (Exception e) {
			System.out.println("error:" + e.getMessage());
			con.rollback();
		} finally {
			con.close();
		}

	}

	public void delete(int id) throws SQLException {

		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");
			con.setAutoCommit(false);

			PreparedStatement pstmt = con.prepareStatement("delete from parkingslot where id=?");
			pstmt.setInt(1, id);
			int i = pstmt.executeUpdate();
			System.out.println("data deleted at row " + i);
			con.commit();

		}  catch (Exception e) {
			System.out.println("error:" + e.getMessage());
			con.rollback();
		} finally {
			con.close();
		}

	}

	public ParkingSlotBean findByPk(int id) throws Exception {

		Connection con = null;
		ParkingSlotBean bean = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/rays", "root", "root");

			PreparedStatement pstmt = con.prepareStatement("select * from parkingslot where id = ?");
			pstmt.setInt(1, id);

			ResultSet rs = pstmt.executeQuery();

			while (rs.next()) {
				bean = new ParkingSlotBean();
				bean.setId(rs.getInt("id"));
				bean.setSlotNumber(rs.getString("slotNumber"));
				bean.setVehicleType(rs.getString("vehicleType"));
				bean.setParkingFloor(rs.getInt("parkingFloor"));
				bean.setHourlyRate(rs.getDouble("hourlyRate"));
				bean.setAvailabilityStatus(rs.getString("availabilityStatus"));
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			con.close();
		}
		 return bean;

	}

}
