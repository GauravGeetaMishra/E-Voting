package com.voting.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.voting.dto.UserDto;
import com.voting.utils.DBUtils;

public class VotingDaoImpl implements VotingDao {
	private Connection cn;
	private PreparedStatement pst1,pst2, pst3,pst4;
	
	
	public VotingDaoImpl() throws SQLException{
		cn = DBUtils.openConnection();
		pst1 = cn.prepareStatement("insert into voting(voter_id,candidate_id) values(?,?)");
		pst2 = cn.prepareStatement("SELECT TIMESTAMPDIFF(YEAR, dob, CURDATE()) AS age FROM voter where voter_id = ?");
		pst3=cn.prepareStatement("select * from voter u inner join voting v on u.voter_id=v.voter_id where u.user_id=?");
		pst4 = cn.prepareStatement("SELECT user_id,voter_id,name,father_name FROM voter WHERE user_id = ?");
		System.out.println("Voting Dao IS created");
		
	}
	
	
	

	@Override
	public void cleanUp() throws SQLException {
		
		if(pst1 !=null) {
			pst1.close();
			pst1=null;
		}
		if(pst2 !=null) {
			pst2.close();
			pst2=null;
		}
		if(pst3 !=null) {
			pst3.close();
			pst3=null;
		}
		if(pst4 !=null) {
			pst4.close();
			pst4=null;
		}
		DBUtils.closeConnection();
		// TODO Auto-generated method stub

	}
	public UserDto voterdetail(Long id)throws SQLException{
		pst4.setLong(1, id);
		try(ResultSet rst = pst4.executeQuery()){
			if(rst.next()) {
			
				return new UserDto(rst.getLong(1), rst.getInt(2),rst.getString(3),rst.getString(4));
			}
		}
		return null;
			
		
	}
	public String votedOrNot(Long id) throws SQLException{
		pst3.setLong(1, id);
		try(ResultSet rst = pst3.executeQuery()){
			if(rst.next()) {
				return "You Have Already Voted";
			}
		
		}
		return "next";
		
	}
	
	public boolean isEligible(int id) throws SQLException{
		pst2.setInt(1, id);
		try(ResultSet rst = pst2.executeQuery()){
			if(rst.next()) {
				int age = rst.getInt(1);
				
				if(age<18) {
					return false;
				}
			}
			
		}
	
		return true;
	}

	@Override
	public String vote(int voterId, int candidateId) throws SQLException {
	    boolean isEligible = isEligible(voterId);

	    if (isEligible) {
	        pst1.setInt(1, voterId);
	        pst1.setInt(2, candidateId);

	        int rows = pst1.executeUpdate();

	        if (rows == 1) {
	            return "You have cast the vote successfully";
	        }
	    } 
	    else {
	        return "You are not Eligible (Below 18)";
	    }

	    return "Something went wrong, Try Again";
	}
}

