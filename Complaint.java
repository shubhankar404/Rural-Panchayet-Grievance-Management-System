package com.entity.complaint;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.entity.Address.Village;
import com.entity.user.Department;
import com.entity.user.User;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "complaint")
public class Complaint {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private String title;
	private String description;

	@Enumerated(EnumType.STRING)
	private ComplaintStatus status;

	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	@ManyToOne
	@JoinColumn(name = "village_id", nullable = false)
	private Village village;

	@ManyToOne
	@JoinColumn(name = "department_id", nullable = false)
	private Department department;

	// ======== Getters & Setters ========
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public ComplaintStatus getStatus() {
		return status;
	}

	public void setStatus(ComplaintStatus status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Village getVillage() {
		return village;
	}

	public void setVillage(Village village) {
		this.village = village;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	// ======== NEW Formatted Date Getters for JSP ========
	public String getCreatedAtFormatted() {
		if (createdAt != null) {
			return createdAt.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
		}
		return "N/A";
	}

	public String getUpdatedAtFormatted() {
		if (updatedAt != null) {
			return updatedAt.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));
		}
		return "N/A";
	}
}
