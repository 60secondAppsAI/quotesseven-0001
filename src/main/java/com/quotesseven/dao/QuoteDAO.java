package com.quotesseven.dao;

import java.util.List;
import java.util.Date;

import com.quotesseven.dao.GenericDAO;
import com.quotesseven.domain.Quote;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface QuoteDAO extends GenericDAO<Quote, Integer> {
  
	List<Quote> findAll();
	


}

