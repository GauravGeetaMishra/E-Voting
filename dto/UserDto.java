package com.voting.dto;

public class UserDto {
	private Long id;
	private int voterId; 
	private String voterName;
	private String fatherName;
	private String candidateName;
	private int candidateId;
	private String party;
	private Long totalVote;
	
	
	
	
	public String getcandidateName() {
		return candidateName;
	}



	public void setcandidateName(String candidateName) {
		this.candidateName = candidateName;
	}



	public UserDto(Long id, int voterId, String voterName,String fatherName) {
		super();
		this.id = id;
		this.voterId = voterId;
		this.voterName = voterName;
		this.fatherName = fatherName;
		
	}
	
	
	
	public UserDto(int candidateId, String candidateName,  String party, Long totalVote) {
		super();
		this.candidateId = candidateId;
		this.candidateName = candidateName;
		this.party = party;
		this.totalVote = totalVote;
	}



	public int getCandidateId() {
		return candidateId;
	}



	public void setCandidateId(int candidateId) {
		this.candidateId = candidateId;
	}



	public String getParty() {
		return party;
	}



	public void setParty(String party) {
		this.party = party;
	}



	public Long getTotalVote() {
		return totalVote;
	}



	public void setTotalVote(Long totalVote) {
		this.totalVote = totalVote;
	}



	public int getVoterId() {
		return voterId;
	}
	public void setVoterId(int voterId) {
		this.voterId = voterId;
	}
	public String getVoterName() {
		return voterName;
	}
	public void setVoterName(String voterName) {
		this.voterName = voterName;
	}
	

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}



	public String getFatherName() {
		return fatherName;
	}



	public void setFatherName(String fatherName) {
		this.fatherName = fatherName;
	}

}
