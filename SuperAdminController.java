package com.user.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.AddressRepository.BlockRepository;
import com.entity.Address.Block;
import com.entity.Address.Panchyet;
import com.user.Service.SuperAdminService;
import com.userDTO.AdminDto;
import com.userDTO.SuperAdminDto;
import com.userDTO.SuperAdminLoginDto;

@Controller
@RequestMapping("/super/admin")
public class SuperAdminController {
	@Autowired
	private SuperAdminService superadminService;
	@Autowired
	private BlockRepository blockRepository;
	
	@PostMapping("/register")
	public String register(@ModelAttribute SuperAdminDto superadminDto)
	{
		try {
		superadminService.register(superadminDto);
		
		return "redirect:/index";
		}catch(Exception e)
		{
			 return "superadminRegister";
		}
	}
	
	//------------->>
	
	  @GetMapping("/register")
	    public String showAdminRegisterPage( Model model) {
	        List<Block> block = blockRepository.findByNameIsNotNullAndNameNotOrderByNameAsc("");
	        model.addAttribute("block", block);
	        model.addAttribute("superadminDto", new SuperAdminDto());
	        return "superadminRegister";
	    }
	
	
	//--------->>
	
	@PostMapping("/login")
	public String login(@ModelAttribute SuperAdminLoginDto superadminloginDto, Model model)
	{
		try {
			superadminService.login(superadminloginDto);
			model.addAttribute("successMessage", "superadmin Login Success");
			return"superadminLogin";
			
		}catch(RuntimeException e)
		{
			model.addAttribute("errorMessage",e.getMessage());
			return"superadminLogin";
		}
		
	}
	
	

}
