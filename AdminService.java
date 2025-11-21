package com.user.Service;

import com.entity.user.Admin;
import com.userDTO.AdminDto;
import com.userDTO.AdminLoginDto;
import com.userDTO.ChangePasswordDto;

public interface AdminService {
	void register(AdminDto adminDto);
	Admin login(AdminLoginDto adminloginDto);
	void changepassword(ChangePasswordDto changepasswordDto);

}
