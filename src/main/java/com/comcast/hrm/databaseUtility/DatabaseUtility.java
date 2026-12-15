package com.comcast.hrm.databaseUtility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtility {
	Connection conn;
	public void connectToDB(String url,String username, String password) throws SQLException {
		conn=DriverManager.getConnection(url,username,password);
	}
	
	public void connectToDB() throws SQLException {
		try {
		conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/orangehrm_testdata", "root", "root");
		}catch(Exception e) {System.out.print(e);}
	}
	
	public ResultSet executeSelectQuery(String Query) throws SQLException {
		Statement stat=conn.createStatement();
		ResultSet resultset= stat.executeQuery(Query);
		return resultset;
	}
	
	public int executeNonSelectQuery(String Query) throws SQLException {
		Statement stat=conn.createStatement();
		int resultset= stat.executeUpdate(Query);
		return resultset;
	}
	
	public void closeConnection() throws SQLException {
		if(conn!=null) {
			conn.close();
		}
	}


}
