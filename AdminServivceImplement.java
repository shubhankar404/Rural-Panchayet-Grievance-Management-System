package com.user.ServiceImplement;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.AddressRepository.PanchyetRepository;
import com.entity.Address.Panchyet;
import com.entity.user.Admin;
import com.user.Service.AdminService;
import com.user.repository.AdminRepository;
import com.userDTO.AdminDto;
import com.userDTO.AdminLoginDto;
import com.userDTO.ChangePasswordDto;

@Service
public class AdminServivceImplement implements AdminService{
	
	@Autowired
	private AdminRepository adminRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	private PanchyetRepository panchyetRepository;
	// Creating defult constructor here
	public AdminServivceImplement(AdminRepository adminRepository, PasswordEncoder passwordEncoder,PanchyetRepository panchyetRepository)
	{
		this.adminRepository= adminRepository;
		this.passwordEncoder = passwordEncoder;
		this.panchyetRepository = panchyetRepository;
	}
	
	
	
	public void register(AdminDto adminDto)
	{
		if(adminRepository.existsByEmail(adminDto.getEmail()) || adminRepository.existsByMobile(adminDto.getMobile()))
		{
			throw new RuntimeException("Email or Mobile already registerd !");
		}
		
		Admin admin =  new Admin();
		
		admin.setName(adminDto.getName());
		admin.setPassword(passwordEncoder.encode(adminDto.getPassword()));
		admin.setEmail(adminDto.getEmail());
		admin.setMobile(adminDto.getMobile());
		admin.setAddress(adminDto.getAddress());
		
		Panchyet panchyet = panchyetRepository.findById(adminDto.getPanchyetId()).orElseThrow(()-> new RuntimeException("Invaild Panchyet Id"));
		admin.setPanchyet(panchyet);
		adminRepository.save(admin);
		
	}
	
	public Admin login(AdminLoginDto adminloginDto)
	{
		Admin admin = adminRepository.findByEmail(adminloginDto.getEmail()).orElseThrow(()-> new RuntimeException("Invalid Email"));
		
		if(!passwordEncoder.matches(adminloginDto.getPassword(), admin.getPassword()))
		{
			throw new  RuntimeException("Invaild password");
		}
		return admin;
	}
	
	
	public void changepassword(ChangePasswordDto changepasswordDto)
	{
		Admin admin= adminRepository.findByEmail(changepasswordDto.getEmail()).orElseThrow(()-> new RuntimeException("Invalid user"));
		if(!passwordEncoder.matches(changepasswordDto.getOldpassword(), admin.getPassword()))
		{
			throw new RuntimeException("old Password Doesn't Match");
		}
		if(!changepasswordDto.getNewpassword().equals(changepasswordDto.getConfirmpassword()))
		{
			throw new RuntimeException("New password and Confirm password do not match");
		}
		
		admin.setPassword(passwordEncoder.encode(changepasswordDto.getNewpassword()));
		adminRepository.save(admin);
	}
	
	

}
