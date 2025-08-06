package com.crm.generic.databaseutility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class DatabaseUtility {
	
	Connection conn;
	/**
	 * @author Ashwani Verma
	 * This method is used to connect with Database.
	 * @param url
	 * @param username
	 * @param password
	 * @throws SQLException
	 */
	
	public void getDBConnection(String url, String username, String password) throws SQLException {
		try {
			Driver driverRef = new Driver();
		DriverManager.registerDriver(driverRef);
		conn = DriverManager.getConnection(url,username,password);
		}catch (Exception e) {
			
		}
	}
	
	/**
	 * @author Ashwani Verma
	 * This method is used to disconnect with Database.
	 * @throws SQLException
	 */
	public void closeDataBaseConnection() throws SQLException {
		try {
			conn.close();
		} catch (Exception e) {
			
		}
	}
	
	/**
	 * @author Ashwani Verma
	 * This method is use to run select query.
	 * @param query
	 * @return
	 * @throws SQLException
	 */
	
	public ResultSet executeSelectQuery(String query) throws SQLException {
		ResultSet result=null;
		Statement state = conn.createStatement();
	    result = state.executeQuery(query);
	 return result;
	}
	
	/**
	 * @author Ashwani Verma
	 * This method is used to run the non select query.
	 * @param query
	 * @return
	 */
	
	public int executeNonSelectQuery(String query) {
		int result=0;
		try {
			Statement state = conn.createStatement();
		 result = state.executeUpdate(query);
		} catch ( Exception e) {
			
		}
		return result;
	}
}
