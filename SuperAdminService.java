package com.user.Service;


import com.userDTO.SuperAdminDto;
import com.userDTO.SuperAdminLoginDto;

public interface SuperAdminService {
	
	
	
	public void register(SuperAdminDto superadminDto);
	void login(SuperAdminLoginDto superadminloginDto);

}
