package com.user.Service;

import java.util.List;

import com.entity.Address.Panchyet;
import com.entity.complaint.Complaint;
import com.entity.complaint.ComplaintStatus;
import com.entity.user.User;
import com.userDTO.ComplaintDto;

public interface ComplaintService {

	void register(ComplaintDto complaintDto, User user);
	
	Long countTotalByPanchayat(Panchyet panchayat);
	Long countByStatusAndPanchayat(ComplaintStatus status, Panchyet panchayat);
	List <Complaint>findByStatusAndPanchyet(ComplaintStatus status, Panchyet panchyet);
	
	
}
