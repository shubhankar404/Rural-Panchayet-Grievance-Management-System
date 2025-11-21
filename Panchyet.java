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
@Table(name = "panchyet")
public class Panchyet {
	@Id
	@GeneratedValue(strategy =GenerationType.IDENTITY )
	private long id;
	private String  name;
	
	@ManyToOne()
	@JoinColumn(name = "block_id",nullable= false)
	private Block block;
	
	@OneToMany(mappedBy = "panchyet")
	private List <Village>village;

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

	public Block getBlock() {
		return block;
	}

	public void setBlock(Block block) {
		this.block = block;
	}

	public List<Village> getVillage() {
		return village;
	}

	public void setVillage(List<Village> village) {
		this.village = village;
	}
	
	
	

}
