package com.user.Controller;

import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.AddressRepository.PanchyetRepository;
import com.entity.Address.Panchyet;
import com.entity.complaint.Complaint;
import com.entity.complaint.ComplaintStatus;
import com.entity.user.Admin;
import com.user.Service.AdminService;
import com.user.Service.ComplaintService;
import com.userDTO.AdminDto;
import com.userDTO.AdminLoginDto;
import com.userDTO.ChangePasswordDto;

import jakarta.servlet.http.HttpSession;




@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private PanchyetRepository panchyetRepository; 
    
    @Autowired
    private ComplaintService complaintService;

    @PostMapping("/register")
    public String register(@ModelAttribute AdminDto adminDto) {
        try {
            adminService.register(adminDto);
            return"redirect:/admin/login";
        } catch (Exception e) {     
        	return"adminRegister";
        }
    }
    //------
    @GetMapping("/register")
    public String showAdminRegisterPage( Model model) {
    	
        List<Panchyet> panchayats = panchyetRepository.findByNameIsNotNullAndNameNotOrderByNameAsc("");
        model.addAttribute("panchayats", panchayats);
        model.addAttribute("adminDto", new AdminDto());
        return "adminRegister";
    }

    
    
    //----------------------------------------
    @PostMapping("/login")
    public String login(@ModelAttribute AdminLoginDto adminloginDto, Model model,HttpSession httpsession)
    {    	
    	
    	try {
    		
    		Admin admin = adminService.login(adminloginDto);
    		
    		httpsession.setAttribute("loginadmin", admin);
    		httpsession.setAttribute("email", admin.getEmail());
    		adminService.login(adminloginDto);
    		//model.addAttribute("successMessage","Login Success");
    		return "redirect:/admin/dashboard";
    		
    	}catch(RuntimeException e)
    	{
    		model.addAttribute("errorMessage",e.getMessage());
    		 return "adminLogin";
    		
    	}
    }
    
    @GetMapping("/dashboard")
    public String adminDashboard(HttpSession httpsession, Model model,@RequestParam(value = "section", required = false) String section, @RequestParam(value = "status", required = false) ComplaintStatus status)
    {
    	Admin admin =(Admin) httpsession.getAttribute("loginadmin");
    	
    	if(admin == null)
    	{
    		return "redirect:/admin/login";
    	}
    	
    	
    	Panchyet panchyet = admin.getPanchyet();
    	Long totalcomplaints = complaintService.countTotalByPanchayat(panchyet);
    	Long pending = complaintService.countByStatusAndPanchayat(ComplaintStatus.PENDING, panchyet);
    	Long inProgress = complaintService.countByStatusAndPanchayat(ComplaintStatus.IN_PROGRESS, panchyet);
    	Long resolve = complaintService.countByStatusAndPanchayat(ComplaintStatus.RESOLVED, panchyet);
    	Long reject = complaintService.countByStatusAndPanchayat(ComplaintStatus.REJECTED, panchyet);
    	
    	model.addAttribute("totalcomplaints", totalcomplaints);
    	model.addAttribute("pendingcount", pending);
    	model.addAttribute("inprogresscount", inProgress);
    	model.addAttribute("resolvecount", resolve);
    	model.addAttribute("rejectcount", reject);

    	
    	if("changePassword".equals(section))
    	{
    		 model.addAttribute("changepasswordDto", new ChangePasswordDto());
    	}
    	if ("complaints".equals(section) && status != null) {
    		
            List<Complaint> complaintList = complaintService.findByStatusAndPanchyet(status, panchyet);

    		
    		for (Complaint complaint : complaintList) {
        	    if (complaint.getDepartment() == null) {
        	        System.out.println("Complaint ID " + complaint.getId() + " has no department assigned.");
        	    } else {
        	        System.out.println("Complaint ID " + complaint.getId() + " is assigned to department: " + complaint.getDepartment().getName());
        	    }
        	}
    		
    		
    		//---
            	
                model.addAttribute("complaints", complaintList);
                model.addAttribute("selectedStatus", status.name());
            } 
    	
    	
    	return"adminDashboard";
    	
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession httpsession)
    {
    	httpsession.invalidate();
    	return"redirect:/index";
    }
    
    @PostMapping("/change-password")
    public String changepassword(@ModelAttribute ChangePasswordDto changepasswordDto , HttpSession httpsession,Model model, RedirectAttributes redirectAttributes)
    {
    	String email = (String)httpsession.getAttribute("email");
    	if(email==null)
    	{
    		return"redirect:/admin/login";
    	}
    	try {
    		changepasswordDto.setEmail(email);
    		
    		adminService.changepassword(changepasswordDto);
    		
    		redirectAttributes.addFlashAttribute("successMessage", "Password Change Success");
    		//model.addAttribute("successMessage","Password Change Success");
    		
    		
    	}catch(RuntimeException e)
    	{
    		 e.printStackTrace();
    		 redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
    		 //model.addAttribute("errorMessage", e.getMessage());
    	}
    	
    	return"redirect:/admin/dashboard?section=changePassword";
    }
    
//    @GetMapping("/change-password")
//    public String showChangePasswordPage(Model model) {
//        model.addAttribute("changepasswordDto", new ChangePasswordDto());
//        return "adminChangePassword"; // JSP page name
//    }

}	

