package com.iispl.dto;

import java.util.List;

public class AccountDTO {

	private int accountId;
	private String accountNumber;
	private String accountHolder;
	private String branchName;
	private String accountType;

	private List<ChequeDTO> cheques;

	public AccountDTO() {
	}

	public int getAccountId() {
		return accountId;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getAccountHolder() {
		return accountHolder;
	}

	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}

	public String getBranchName() {
		return branchName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public List<ChequeDTO> getCheques() {
		return cheques;
	}

	public void setCheques(List<ChequeDTO> cheques) {
		this.cheques = cheques;
	}
}