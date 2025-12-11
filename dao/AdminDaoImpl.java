package com.voting.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.voting.dto.UserDto;
import com.voting.utils.DBUtils;

public class AdminDaoImpl implements AdminDao {
	private Connection cn;
	private PreparedStatement pst1;
	
	public AdminDaoImpl() throws SQLException{
		cn = DBUtils.openConnection();
		pst1=cn.prepareStatement("SELECT c.id, c.name, c.party, COUNT(v.candidate_id) AS TotalVotes FROM candidates c LEFT JOIN voting v ON c.id = v.candidate_id GROUP BY c.id, c.name, c.party ORDER BY TotalVotes DESC LIMIT 2");
	}

	@Override
	public void cleanUp() throws SQLException {
		// TODO Auto-generated method stub
		if(pst1!=null) {
			pst1.close();
			pst1=null;
		}
		DBUtils.closeConnection();

	}

	@Override
	public List<UserDto> fetTopTwocandidates() throws SQLException {
		List<UserDto> list = new ArrayList();
		try(ResultSet rst = pst1.executeQuery()){
			while(rst.next()) {
			list.add(new UserDto(rst.getInt(1),rst.getString(2),rst.getString(3),rst.getLong(4)));
			}
		}
			
			
			return list;
		
	}

	@Override
	public UserDto fetAllCandidates() throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

}
