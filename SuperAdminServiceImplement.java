package com.user.ServiceImplement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.AddressRepository.BlockRepository;
import com.entity.Address.Block;
import com.entity.user.superAdmin;
import com.user.Service.SuperAdminService;
import com.user.repository.SuperAdminRepository;
import com.userDTO.SuperAdminDto;
import com.userDTO.SuperAdminLoginDto;

@Service
public class SuperAdminServiceImplement implements SuperAdminService{
	
	@Autowired
	private SuperAdminRepository superAdminRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private BlockRepository blockRepository;
	
	
	public SuperAdminServiceImplement(SuperAdminRepository superAdminRepository, PasswordEncoder passwordEncoder, BlockRepository blockRepository )
	{
		this.superAdminRepository = superAdminRepository;
		this.passwordEncoder = passwordEncoder;
		this.blockRepository = blockRepository;
	}
	
	public void register(SuperAdminDto superadminDto)
	{
		if(superAdminRepository.existsByEmail(superadminDto.getEmail()) || superAdminRepository.existsByMobile(superadminDto.getMobile()))
		{
			throw new RuntimeException("Email or Mobile number already Registerd");
		}
		
		superAdmin superadmin  = new superAdmin();
		
		superadmin.setName(superadminDto.getName());
		superadmin.setPassword(passwordEncoder.encode(superadminDto.getPassword()));
		superadmin.setEmail(superadminDto.getEmail());
		superadmin.setMobile(superadminDto.getMobile());
		superadmin.setAddress(superadminDto.getAddress());
		
		Block block =blockRepository.findById(superadminDto.getBlockId()).orElseThrow(()-> new RuntimeException("Invaild Block Id"));
		
		superadmin.setBlock(block);
		superAdminRepository.save(superadmin);
	}
	
	public void login( SuperAdminLoginDto superadminloginDto)
	{
	
	superAdmin superadmin = superAdminRepository.findByEmail(superadminloginDto.getEmail()).orElseThrow(()-> new RuntimeException("Invaild Email"));
	
	if(!passwordEncoder.matches(superadminloginDto.getPassword(), superadmin.getPassword()))
	{
		throw new RuntimeException("Invaild password");
	}
	}

}
