package com.voting.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.voting.dto.UserDto;
import com.voting.utils.DBUtils;

public class CandidateDaoImpl implements CandidateDao {
	private Connection cn;
	private PreparedStatement pst1,pst2,pst3,pst4;
	
	public CandidateDaoImpl() throws SQLException{
		cn= DBUtils.openConnection();
		pst1 = cn.prepareStatement("SELECT c.id, c.name, c.party, COUNT(v.candidate_id) AS TotalVotes FROM candidates c LEFT JOIN voting v ON c.id = v.candidate_id GROUP BY c.id, c.name, c.party ORDER BY TotalVotes DESC");
		pst2=cn.prepareStatement("delete from candidates where id=?");
		pst4=cn.prepareStatement("delete from voting where candidate_id=?");
		pst3=cn.prepareStatement("UPDATE candidates SET name = ?, party = ? WHERE id = ?");
	}

	@Override
	public void cleanUp() throws SQLException {
		if(pst1!=null) {
			pst1.close();
			pst1=null;
		}
		if(pst2!=null) {
			pst2.close();
			pst2=null;
		}
		if(pst3!=null) {
			pst3.close();
			pst3=null;
		}
		if(pst4!=null) {
			pst4.close();
			pst4=null;
		}
		
		DBUtils.closeConnection();
		// TODO Auto-generated method stub

	}

	@Override
	public List<UserDto> fetAllCandidates() throws SQLException {
		List<UserDto> list = new ArrayList();
		try(ResultSet rst = pst1.executeQuery()){
			while(rst.next()) {
			list.add(new UserDto(rst.getInt(1),rst.getString(2),rst.getString(3),rst.getLong(4)));
			}
		}
			
			
			return list;
	}
	public boolean deletevotingofCandidate(int id)throws SQLException{
		pst4.setInt(1, id);
		int row = pst4.executeUpdate();
		if(row>0) {
			return true;
		}
		return false;
		
		
	}
	public String delete(int id) throws SQLException{
		boolean deletevotingofCandidate = deletevotingofCandidate(id);
		if(deletevotingofCandidate) {
			pst2.setInt(1, id);
		
		int row = pst2.executeUpdate();
		if(row==1) {
			return "Candidate Deleted";
		}}
		
		return "Something Went wrong";
	}
	public String update(String name, String party,int id) throws SQLException{
		pst3.setString(1, name);
		pst3.setString(2, party);
		pst3.setInt(3, id);
		int row = pst3.executeUpdate();
		if(row==1) {
			return "User Updated Successfully";
		}
		return "Not Updated";
		
	}

}
