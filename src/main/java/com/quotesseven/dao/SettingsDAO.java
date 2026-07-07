package com.quotesseven.dao;

import java.util.List;
import java.util.Date;

import com.quotesseven.dao.GenericDAO;
import com.quotesseven.domain.Settings;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface SettingsDAO extends GenericDAO<Settings, Integer> {
  
	List<Settings> findAll();
	


}

