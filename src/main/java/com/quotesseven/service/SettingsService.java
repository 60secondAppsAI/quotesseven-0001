package com.quotesseven.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.quotesseven.domain.Settings;
import com.quotesseven.dto.SettingsDTO;
import com.quotesseven.dto.SettingsSearchDTO;
import com.quotesseven.dto.SettingsPageDTO;
import com.quotesseven.dto.SettingsConvertCriteriaDTO;
import com.quotesseven.service.GenericService;
import com.quotesseven.dto.common.RequestDTO;
import com.quotesseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SettingsService extends GenericService<Settings, Integer> {

	List<Settings> findAll();

	ResultDTO addSettings(SettingsDTO settingsDTO, RequestDTO requestDTO);

	ResultDTO updateSettings(SettingsDTO settingsDTO, RequestDTO requestDTO);

    Page<Settings> getAllSettingss(Pageable pageable);

    Page<Settings> getAllSettingss(Specification<Settings> spec, Pageable pageable);

	ResponseEntity<SettingsPageDTO> getSettingss(SettingsSearchDTO settingsSearchDTO);
	
	List<SettingsDTO> convertSettingssToSettingsDTOs(List<Settings> settingss, SettingsConvertCriteriaDTO convertCriteria);

	SettingsDTO getSettingsDTOById(Integer settingsId);



	
}
