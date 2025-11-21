package com.user.ServiceImplement;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
import org.springframework.stereotype.Service;

import com.AddressRepository.VillageRepository;
import com.entity.Address.Village;

//import org.springframework.stereotype.Service;

import com.entity.user.User;
import com.user.Service.UserService;
import com.user.repository.UserRepository;
import com.userDTO.ChangePasswordDto;
import com.userDTO.UserDto;
import com.userDTO.UserLoginDto;



@Service
public class UserServiceImp implements UserService{
	
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private VillageRepository villageRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;

	
	   @Autowired
	    public UserServiceImp(UserRepository userRepository, PasswordEncoder passwordEncoder, VillageRepository villageRepository) {
	        this.userRepository = userRepository;
	        this.passwordEncoder = passwordEncoder;
	        this.villageRepository = villageRepository;
	    }
	
	public void register(UserDto userDto)
	{
		if(userRepository.existsByEmail(userDto.getEmail()) || userRepository.existsByMobile(userDto.getMobile()))
		{
			throw new RuntimeException("Email or Mobile already registerd !");
		}
		
		// Creating village object here
		User user = new User();
		
		user.setName(userDto.getName());
		user.setMobile(userDto.getMobile());
		user.setEmail(userDto.getEmail());
		user.setPassword(passwordEncoder.encode(userDto.getPassword()));
		Village village = villageRepository.findById(userDto.getVillageId()).orElseThrow(()->new RuntimeException("VillageId Not found"));
//		user.setPassword(userDto.getPassword());	
		user.setVillage(village);
		
		
		userRepository.save(user);
	}
	
	public User login(UserLoginDto userloginDto)
	{
		User user = userRepository.findByEmail(userloginDto.getEmail()).orElseThrow(()-> new RuntimeException("Invaild Email"));
		
		if(!passwordEncoder.matches(userloginDto.getPassword(),user.getPassword()))
		{
			throw new RuntimeException("Invaild Password");
		}
			
		return user;
	}
	
	public void changePassword(ChangePasswordDto changepasswordDto)
	{
		User user = userRepository.findByEmail(changepasswordDto.getEmail()).orElseThrow(()-> new RuntimeException("Invaild user"));
		
		if(!passwordEncoder.matches(changepasswordDto.getOldpassword(), user.getPassword()))
		{
			throw new RuntimeException("Old password Doesn't Match");
		}
		if(!changepasswordDto.getNewpassword().equals(changepasswordDto.getConfirmpassword()))
		{
			throw new RuntimeException("New password and Confirm password do not match");
		}
		
		user.setPassword(passwordEncoder.encode(changepasswordDto.getNewpassword()));
		userRepository.save(user);
	}

}
