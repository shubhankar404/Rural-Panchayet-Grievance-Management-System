package com.user.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.entity.user.User;
import com.user.Service.ComplaintService;
import com.user.repository.ComplaintRepository;
import com.user.repository.DepartmentRepository;
import com.user.repository.UserRepository;
import com.userDTO.ComplaintDto;

import jakarta.servlet.http.HttpSession;



@Controller
@RequestMapping("/complaint")
public class ComplaintController {
	
	@Autowired
	private ComplaintService complaintService;
	@Autowired
	private DepartmentRepository departmentRepository;
	@Autowired
	private ComplaintRepository complaintRepository;
	

	@PostMapping("/register")
	public String register(@ModelAttribute ComplaintDto complaintDto , Model model , HttpSession httpsession,RedirectAttributes redirectAttributes)
	{
		
	    
	   
		try {
			User user = (User)httpsession.getAttribute("user");
			complaintService.register(complaintDto, user);
			redirectAttributes.addFlashAttribute("successMessage","Complaint register success");
			return "redirect:/user/dashboard?section=complaint";
			
		}catch(RuntimeException e)
		{
			
			redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
			model.addAttribute("departments", departmentRepository.findAll());
			return "redirect:/user/dashboard?section=complaint";
			
		}
		
		
	}
	
	@GetMapping("/register")
	public String showDepartment(Model model, HttpSession httpsession)
	{
		
		
		model.addAttribute("complaintDto", new ComplaintDto());
		model.addAttribute("complaints", complaintRepository.findAll());
		model.addAttribute("departments", departmentRepository.findAll());
		
		
		return "redirect:/user/dashboard?section=complaint";
	}
}
