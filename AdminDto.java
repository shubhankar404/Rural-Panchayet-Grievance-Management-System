package com.userDTO;

import java.util.Date;

public class AdminDto {
	private long id;
	private String name;
	private String email;
	private String mobile;
	private String address;
	private String password;
	private Date createdAt;
	private String Status;
	private long panchyetId;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	public void setMobile(String mobile)
	{
		this.mobile = mobile;
	}
	
	public String getMobile()
	{
		return mobile;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public String getStatus() {
		return Status;
	}

	public void setStatus(String status) {
		Status = status;
	}

	public long getPanchyetId() {
		return panchyetId;
	}

	public void setPanchyetId(long panchyetId) {
		this.panchyetId = panchyetId;
	}
	
}
