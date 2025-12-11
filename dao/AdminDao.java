package com.voting.dao;

import java.sql.SQLException;
import java.util.List;

import com.voting.dto.UserDto;

public interface AdminDao extends BaseDao{
	List<UserDto> fetTopTwocandidates() throws SQLException;
	UserDto fetAllCandidates() throws SQLException;

}
