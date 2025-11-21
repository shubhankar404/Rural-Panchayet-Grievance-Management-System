package com.entity.Address;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
@Entity
@Table(name = "village")
public class Village {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String name;
	
	@ManyToOne()
	@JoinColumn(name = "panchyet_id", nullable =false)
	private Panchyet panchyet;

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

	public Panchyet getPanchyet() {
		return panchyet;
	}

	public void setPanchyet(Panchyet panchyet) {
		this.panchyet = panchyet;
	}
	
	

}
