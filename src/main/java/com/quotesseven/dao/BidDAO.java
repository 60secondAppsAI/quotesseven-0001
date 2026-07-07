package com.quotesseven.dao;

import java.util.List;
import java.util.Date;

import com.quotesseven.dao.GenericDAO;
import com.quotesseven.domain.Bid;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface BidDAO extends GenericDAO<Bid, Integer> {
  
	List<Bid> findAll();
	


}

