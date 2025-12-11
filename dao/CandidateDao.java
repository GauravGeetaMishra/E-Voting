package com.voting.dao;

import java.sql.SQLException;
import java.util.List;

import com.voting.dto.UserDto;

public interface CandidateDao extends BaseDao{
	List<UserDto> fetAllCandidates() throws SQLException;
	String update(String name, String Party,int id) throws SQLException;
	String delete(int candidateId) throws SQLException;

}
