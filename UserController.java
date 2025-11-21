package com.user.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.AddressRepository.BlockRepository;
import com.AddressRepository.DistrictRepository;
import com.AddressRepository.PanchyetRepository;
import com.AddressRepository.VillageRepository;
import com.entity.complaint.Complaint;
import com.entity.user.User;
import com.user.Service.UserService;
import com.user.repository.ComplaintRepository;
import com.user.repository.DepartmentRepository;
import com.userDTO.ChangePasswordDto;
import com.userDTO.ComplaintDto;
import com.userDTO.UserDto;
import com.userDTO.UserLoginDto;

import jakarta.servlet.http.HttpSession;



@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private DistrictRepository districtRepository;
    @Autowired
    private BlockRepository blockRepository;
    @Autowired
    private PanchyetRepository panchyetRepository;
    @Autowired
    private VillageRepository villageRepository;
    
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private ComplaintRepository complaintRepository;

    @PostMapping("/register")
    public String registerUser(@ModelAttribute UserDto userDto, Model model, RedirectAttributes redirectAttributes) {
    	try {
        userService.register(userDto);

        return"redirect:/user/login";
    	}catch(Exception e)
    	{  		
    		
    	        redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());

            return "redirect:/user/register";
    	}
       
        
    }
    
    //-------------------------
    
    @GetMapping("/register")
    public String showRegistrationForm(Model model,
        @RequestParam(required = false) Long districtId,
        @RequestParam(required = false) Long blockId,
        @RequestParam(required = false) Long panchyetId
        
        
       ) {

    	if (!model.containsAttribute("userDto")) {
            model.addAttribute("userDto", new UserDto());
        }
        model.addAttribute("districts",districtRepository.findAllByOrderByNameAsc());
        model.addAttribute("selectedDistrictId", districtId);

        if (districtId != null) {
            model.addAttribute("blocks", blockRepository.findByDistrictIdOrderByNameAsc(districtId));
        	model.addAttribute("selectedBlockId", blockId);
        }

        if (blockId != null)
        {
            model.addAttribute("panchyets", panchyetRepository.findByBlockIdOrderByNameAsc(blockId));
        	model.addAttribute("selectedPanchyetId", panchyetId);
        }

        if (panchyetId != null)
            model.addAttribute("villages", villageRepository.findByPanchyetIdOrderByNameAsc(panchyetId));
        
       

        return "userRegister";
    }
    
    //----------------
    
    @PostMapping("/login")
    public String login(@ModelAttribute UserLoginDto userloginDto,Model model,HttpSession httpsession)
    {    	
    	
    	try {
    	 userService.login(userloginDto);
    		User user =userService.login(userloginDto);
    		//model.addAttribute("successMessage","Login Success");
    	 httpsession.setAttribute("name",user.getName() );
    	 httpsession.setAttribute("email", user.getEmail());
    	httpsession.setAttribute("user", user);
    		
    		return "redirect:/user/dashboard";
    		
    	}catch(RuntimeException e)
    	{
    		model.addAttribute("errorMessage",e.getMessage());
//    		 return ResponseEntity.status(401).body(e.getMessage());
    		return "userLogin";
    		
    	}
    }
    
//    @GetMapping("/dashboard")
//    public String userDashboard(HttpSession httpsession)
//    {
//    	String email = (String)httpsession.getAttribute("email");
//    	
//    	if(email ==null)
//    	{
//    		return"redirect:/index";
//    	}
//    	return"userDashboard";
//    }
//    
    @PostMapping("/change-password")
    public String changePassword(@ModelAttribute ChangePasswordDto changepasswordDto, Model model, HttpSession httpsession,RedirectAttributes  redirectAttribute)
    {
    	String email =(String) httpsession.getAttribute("email");
    	
    	if(email ==null)
    	{
    		return"redirect:/user/login";
    	}
    
    	try {
    		
    		
        	changepasswordDto.setEmail(email);
        	
        	
        	userService.changePassword(changepasswordDto);
        	//model.addAttribute("successMessage", "Password Change Success");
        	redirectAttribute.addFlashAttribute("successMessage", "Password Change Success");
        	
    	}catch(RuntimeException e)
    	{
//    		model.addAttribute("errorMessage", e.getMessage());
    		 e.printStackTrace();
    		redirectAttribute.addFlashAttribute("errorMessage", e.getMessage());
    	}
    	return "redirect:/user/dashboard?section=changePassword";
    	
    	
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession httpsession)
    {
    	httpsession.invalidate();
    	return"redirect:/index";
    }
    
    @GetMapping("/dashboard")
    public String userDashboard(@RequestParam(value = "section", required = false) String section,
                                Model model,
                                HttpSession session) {
        String email = (String) session.getAttribute("email");
        User user =(User) session.getAttribute("user");

        if (email == null) {
            return "redirect:/index";
        }

        if ("complaint".equals(section)) {
            model.addAttribute("complaintDto", new ComplaintDto());
            model.addAttribute("departments", departmentRepository.findAll());
        } else if ("changePassword".equals(section)) {
            model.addAttribute("changePasswordDto", new ChangePasswordDto());
        }
        else if("viewComplaintUser".equals(section))
        {
        	List<Complaint> userComplaints = complaintRepository.findByUserId(user.getId());
            model.addAttribute("complaints", userComplaints);
        }
       
        int complaintcount = complaintRepository.countByUserId(user.getId());
        
        model.addAttribute("complaintcount", complaintcount);

        return "userDashboard";
    }

}