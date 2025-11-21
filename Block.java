package com.entity.Address;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="block")
public class Block {
	
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY )
	private long id;
	private String name;
	
	@ManyToOne()
	@JoinColumn(name ="district_id",nullable= false)
	private District district;
	
	@OneToMany(mappedBy = "block")
	private List<Panchyet>panchyet;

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

	public District getDistrict() {
		return district;
	}

	public void setDistrict(District district) {
		this.district = district;
	}

	public List<Panchyet> getPanchyet() {
		return panchyet;
	}

	public void setPanchyet(List<Panchyet> panchyet) {
		this.panchyet = panchyet;
	}
	
	

}
