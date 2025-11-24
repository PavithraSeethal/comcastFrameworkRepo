package com.comcast.crm.generic.databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class DataBaseUtility {

	Connection conn;

	public void getConnection() throws SQLException {
		try {
			Driver driverRef = new Driver();
			DriverManager.registerDriver(driverRef);
			DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm", "root@%", "root");
		} catch (Exception e) {
		}
	}

	public void closeConnection() throws SQLException {
		try {

			conn.close();
		} catch (Exception e) {
		}
	}

	public ResultSet executeSQLQuery(String query) throws SQLException {
		ResultSet result = null;
		try {
			Statement state = conn.createStatement();
			result = state.executeQuery(query);
		} catch (Exception e) {
		}
		return result;
	}

	public int executeNonSQlQuery(String query) throws SQLException {
		int result = 0;
		try {
			Statement state = conn.createStatement();
			result = state.executeUpdate(query);
		} catch (Exception e) {
		}
		return result;

	}
}
