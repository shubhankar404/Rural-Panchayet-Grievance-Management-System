package com.user.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Address.Panchyet;
import com.entity.complaint.Complaint;
import com.entity.complaint.ComplaintStatus;

public interface ComplaintRepository extends JpaRepository<Complaint, Long>{
	
	int countByUserId(Long userId);
	List<Complaint>findByUserId(Long userId);
	Long countByVillagePanchyet(Panchyet panchyet);
	Long countByStatusAndVillagePanchyet(ComplaintStatus status, Panchyet panchyet);
	List<Complaint>findByStatusAndVillagePanchyet(ComplaintStatus status, Panchyet panchyet);

}
