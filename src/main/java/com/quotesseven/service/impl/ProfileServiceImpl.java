package com.quotesseven.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.quotesseven.dao.GenericDAO;
import com.quotesseven.service.GenericService;
import com.quotesseven.service.impl.GenericServiceImpl;
import com.quotesseven.dao.ProfileDAO;
import com.quotesseven.domain.Profile;
import com.quotesseven.dto.ProfileDTO;
import com.quotesseven.dto.ProfileSearchDTO;
import com.quotesseven.dto.ProfilePageDTO;
import com.quotesseven.dto.ProfileConvertCriteriaDTO;
import com.quotesseven.dto.common.RequestDTO;
import com.quotesseven.dto.common.ResultDTO;
import com.quotesseven.service.ProfileService;
import com.quotesseven.util.ControllerUtils;


@Service
public class ProfileServiceImpl extends GenericServiceImpl<Profile, Integer> implements ProfileService {

    private final static Logger logger = LoggerFactory.getLogger(ProfileServiceImpl.class);

	@Autowired
	ProfileDAO profileDao;

	

	@Override
	public GenericDAO<Profile, Integer> getDAO() {
		return (GenericDAO<Profile, Integer>) profileDao;
	}
	
	public List<Profile> findAll () {
		List<Profile> profiles = profileDao.findAll();
		
		return profiles;	
		
	}

	public ResultDTO addProfile(ProfileDTO profileDTO, RequestDTO requestDTO) {

		Profile profile = new Profile();

		profile.setProfileId(profileDTO.getProfileId());

		profile.setBio(profileDTO.getBio());

		profile.setProfilePicture(profileDTO.getProfilePicture());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		profile = profileDao.save(profile);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Profile> getAllProfiles(Pageable pageable) {
		return profileDao.findAll(pageable);
	}

	public Page<Profile> getAllProfiles(Specification<Profile> spec, Pageable pageable) {
		return profileDao.findAll(spec, pageable);
	}

	public ResponseEntity<ProfilePageDTO> getProfiles(ProfileSearchDTO profileSearchDTO) {
	
			Integer profileId = profileSearchDTO.getProfileId(); 
 			String bio = profileSearchDTO.getBio(); 
 			String profilePicture = profileSearchDTO.getProfilePicture(); 
 			String sortBy = profileSearchDTO.getSortBy();
			String sortOrder = profileSearchDTO.getSortOrder();
			String searchQuery = profileSearchDTO.getSearchQuery();
			Integer page = profileSearchDTO.getPage();
			Integer size = profileSearchDTO.getSize();

	        Specification<Profile> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, profileId, "profileId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, bio, "bio"); 
			
			spec = ControllerUtils.andIfNecessary(spec, profilePicture, "profilePicture"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("bio")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("profilePicture")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Profile> profiles = this.getAllProfiles(spec, pageable);
		
		//System.out.println(String.valueOf(profiles.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(profiles.getTotalPages()));
		
		List<Profile> profilesList = profiles.getContent();
		
		ProfileConvertCriteriaDTO convertCriteria = new ProfileConvertCriteriaDTO();
		List<ProfileDTO> profileDTOs = this.convertProfilesToProfileDTOs(profilesList,convertCriteria);
		
		ProfilePageDTO profilePageDTO = new ProfilePageDTO();
		profilePageDTO.setProfiles(profileDTOs);
		profilePageDTO.setTotalElements(profiles.getTotalElements());
		return ResponseEntity.ok(profilePageDTO);
	}

	public List<ProfileDTO> convertProfilesToProfileDTOs(List<Profile> profiles, ProfileConvertCriteriaDTO convertCriteria) {
		
		List<ProfileDTO> profileDTOs = new ArrayList<ProfileDTO>();
		
		for (Profile profile : profiles) {
			profileDTOs.add(convertProfileToProfileDTO(profile,convertCriteria));
		}
		
		return profileDTOs;

	}
	
	public ProfileDTO convertProfileToProfileDTO(Profile profile, ProfileConvertCriteriaDTO convertCriteria) {
		
		ProfileDTO profileDTO = new ProfileDTO();

		profileDTO.setProfileId(profile.getProfileId());

		profileDTO.setBio(profile.getBio());

		profileDTO.setProfilePicture(profile.getProfilePicture());
		
		return profileDTO;
	}

	public ResultDTO updateProfile(ProfileDTO profileDTO, RequestDTO requestDTO) {
		
		Profile profile = profileDao.getById(profileDTO.getProfileId());
		
		profile.setProfileId(ControllerUtils.setValue(profile.getProfileId(), profileDTO.getProfileId()));
		
		profile.setBio(ControllerUtils.setValue(profile.getBio(), profileDTO.getBio()));
		
		profile.setProfilePicture(ControllerUtils.setValue(profile.getProfilePicture(), profileDTO.getProfilePicture()));

        profile = profileDao.save(profile);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ProfileDTO getProfileDTOById(Integer profileId) {
	
		Profile profile = profileDao.getById(profileId);
		
		ProfileConvertCriteriaDTO convertCriteria = new ProfileConvertCriteriaDTO();
		return(this.convertProfileToProfileDTO(profile,convertCriteria));
	}

}
