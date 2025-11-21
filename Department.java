package com.entity.user;

import com.entity.Address.Block;
import com.entity.Address.Panchyet;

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
@Table(name = "department")
public class Department {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String name;
	@Enumerated(EnumType.STRING)
	private DepartmentLevel lavel;
	
	@ManyToOne()
	@JoinColumn(name = "panchyet_id")
	private Panchyet panchyet;
	
	@ManyToOne()
	@JoinColumn(name = "block_id")
	private Block block;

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

	public DepartmentLevel getLavel() {
		return lavel;
	}

	public void setLavel(DepartmentLevel lavel) {
		this.lavel = lavel;
	}

	public Panchyet getPanchyet() {
		return panchyet;
	}

	public void setPanchyet(Panchyet panchyet) {
		this.panchyet = panchyet;
	}

	public Block getBlock() {
		return block;
	}

	public void setBlock(Block block) {
		this.block = block;
	}
	
	

}
