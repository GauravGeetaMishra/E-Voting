package com.voting.entities;

import java.sql.Date;

// vote_id | voter_id | candidate_id | voting_date
public class Voting {
	private int voteId;
	private int voterId;
	private int candidateId;
	private Date votingDate;
	
	public Voting(int voteId, int voterId, int candidateId, Date votingDate) {
		super();
		this.voteId = voteId;
		this.voterId = voterId;
		this.candidateId = candidateId;
		this.votingDate = votingDate;
	}
	public int getVoteId() {
		return voteId;
	}
	public void setVoteId(int voteId) {
		this.voteId = voteId;
	}
	public int getVoterId() {
		return voterId;
	}
	public void setVoterId(int voterId) {
		this.voterId = voterId;
	}
	public int getCandidateId() {
		return candidateId;
	}
	public void setCandidateId(int candidateId) {
		this.candidateId = candidateId;
	}
	public Date getVotingDate() {
		return votingDate;
	}
	public void setVotingDate(Date votingDate) {
		this.votingDate = votingDate;
	}
	

}
