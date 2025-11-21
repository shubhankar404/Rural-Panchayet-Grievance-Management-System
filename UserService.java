package com.user.Service;


import com.entity.user.User;
import com.userDTO.ChangePasswordDto;
import com.userDTO.UserDto;
import com.userDTO.UserLoginDto;

public interface UserService {
	
	void register(UserDto userDto);
	User login(UserLoginDto userloginDto);
	void changePassword(ChangePasswordDto changepasswordDto);

}
