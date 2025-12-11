package com.voting.dao;

import java.sql.SQLException;

import com.voting.dto.UserDto;

public interface VotingDao extends BaseDao{
	String vote(int voterId, int candidateId) throws SQLException;
	boolean isEligible(int id)throws SQLException;
	String votedOrNot(Long id) throws SQLException;
	UserDto voterdetail(Long id) throws SQLException;

}
