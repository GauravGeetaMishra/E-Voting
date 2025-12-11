package com.voting.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtils {
	private static Connection connection;
	private static String dbURL="jdbc:mysql://localhost:3306/election_commission";
	private static String userName="root";
	private static String password="cdac";
	
	public static Connection openConnection() throws SQLException{
		connection = DriverManager.getConnection(dbURL, userName, password);
		return connection;
	}
	public static void closeConnection() {
		if(connection!=null) {
			connection=null;
			DBUtils.closeConnection();
			
		}
		System.out.println("db cn closed !");
	}

	

}
