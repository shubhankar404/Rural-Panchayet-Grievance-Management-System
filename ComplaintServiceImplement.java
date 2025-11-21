package com.user.ServiceImplement;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.entity.Address.Panchyet;
import com.entity.complaint.Complaint;
import com.entity.complaint.ComplaintStatus;
import com.entity.user.Department;
import com.entity.user.User;
import com.user.Service.ComplaintService;
import com.user.repository.ComplaintRepository;
import com.user.repository.DepartmentRepository;
import com.user.repository.UserRepository;
import com.userDTO.ComplaintDto;

@Service
public class ComplaintServiceImplement implements ComplaintService {
	
	@Autowired
	private ComplaintRepository complaintRepository;
	@Autowired
	private DepartmentRepository deparmentRepository;
	@Autowired
	private UserRepository userRepository;
	public void register(ComplaintDto complaintDto, User user)
	{
		User u = userRepository.findById(user.getId()).orElseThrow(()->new RuntimeException("user  Not found"));
		Department department = deparmentRepository.findById(complaintDto.getDepartmentId()).orElseThrow(()-> new RuntimeException("Department Id Not found"));
		Complaint complaint = new Complaint();
		
		complaint.setTitle(complaintDto.getTitle());
		complaint.setDescription(complaintDto.getDescription());
		complaint.setStatus(ComplaintStatus.PENDING);
		complaint.setDepartment(department);
		complaint.setCreatedAt(LocalDateTime.now());              
		complaint.setUpdatedAt(LocalDateTime.now());
		complaint.setVillage(u.getVillage());
		complaint.setUser(u);
		complaintRepository.save(complaint);
	
	}
	public Long countTotalByPanchayat(Panchyet panchyet)
	{
		return complaintRepository.countByVillagePanchyet(panchyet);
	}
	@Override
    public Long countByStatusAndPanchayat(ComplaintStatus status , Panchyet panchyet) {
        return complaintRepository.countByStatusAndVillagePanchyet(status, panchyet);
    }
	
	public List <Complaint>findByStatusAndPanchyet(ComplaintStatus status , Panchyet panchyet)
	{
		return complaintRepository.findByStatusAndVillagePanchyet(status, panchyet);
	}

}
