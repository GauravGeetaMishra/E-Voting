package com.voting.dao;

import java.sql.SQLException;

import com.voting.entities.User;

public interface UserDao extends BaseDao{
	User authenticate(String email, String password) throws SQLException;
	

}
