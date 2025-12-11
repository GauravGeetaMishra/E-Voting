package com.voting.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.voting.entities.User;
import com.voting.utils.DBUtils;

public class UserDaoImpl implements UserDao {
	private Connection cn;
	private PreparedStatement pst1;
	
	
	public UserDaoImpl() throws SQLException{
		cn = DBUtils.openConnection();
		pst1 = cn.prepareStatement("select * from User where email = ? and password = ?");
		
	}
	

	@Override
	public User authenticate(String email, String password) throws SQLException {
		pst1.setString(1, email);
		pst1.setString(2, password);
		try(ResultSet rst = pst1.executeQuery()){
			
			if(rst.next()) {
				return new User (rst.getLong(1), rst.getString(2), rst.getString(3),rst.getString(4),rst.getDate(6),rst.getString(7));
			}
		}
		
		// TODO Auto-generated method stub
		return null;
	}
	
	public void cleanUp() throws SQLException{
		if(pst1 !=null) {
			pst1.close();
			pst1=null;
		}
	
		DBUtils.closeConnection();
		
		
	}

}
