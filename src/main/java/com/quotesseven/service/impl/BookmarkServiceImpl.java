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
import com.quotesseven.dao.BookmarkDAO;
import com.quotesseven.domain.Bookmark;
import com.quotesseven.dto.BookmarkDTO;
import com.quotesseven.dto.BookmarkSearchDTO;
import com.quotesseven.dto.BookmarkPageDTO;
import com.quotesseven.dto.BookmarkConvertCriteriaDTO;
import com.quotesseven.dto.common.RequestDTO;
import com.quotesseven.dto.common.ResultDTO;
import com.quotesseven.service.BookmarkService;
import com.quotesseven.util.ControllerUtils;


@Service
public class BookmarkServiceImpl extends GenericServiceImpl<Bookmark, Integer> implements BookmarkService {

    private final static Logger logger = LoggerFactory.getLogger(BookmarkServiceImpl.class);

	@Autowired
	BookmarkDAO bookmarkDao;

	

	@Override
	public GenericDAO<Bookmark, Integer> getDAO() {
		return (GenericDAO<Bookmark, Integer>) bookmarkDao;
	}
	
	public List<Bookmark> findAll () {
		List<Bookmark> bookmarks = bookmarkDao.findAll();
		
		return bookmarks;	
		
	}

	public ResultDTO addBookmark(BookmarkDTO bookmarkDTO, RequestDTO requestDTO) {

		Bookmark bookmark = new Bookmark();

		bookmark.setBookmarkId(bookmarkDTO.getBookmarkId());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		bookmark = bookmarkDao.save(bookmark);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Bookmark> getAllBookmarks(Pageable pageable) {
		return bookmarkDao.findAll(pageable);
	}

	public Page<Bookmark> getAllBookmarks(Specification<Bookmark> spec, Pageable pageable) {
		return bookmarkDao.findAll(spec, pageable);
	}

	public ResponseEntity<BookmarkPageDTO> getBookmarks(BookmarkSearchDTO bookmarkSearchDTO) {
	
			Integer bookmarkId = bookmarkSearchDTO.getBookmarkId(); 
 			String sortBy = bookmarkSearchDTO.getSortBy();
			String sortOrder = bookmarkSearchDTO.getSortOrder();
			String searchQuery = bookmarkSearchDTO.getSearchQuery();
			Integer page = bookmarkSearchDTO.getPage();
			Integer size = bookmarkSearchDTO.getSize();

	        Specification<Bookmark> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, bookmarkId, "bookmarkId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<Bookmark> bookmarks = this.getAllBookmarks(spec, pageable);
		
		//System.out.println(String.valueOf(bookmarks.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(bookmarks.getTotalPages()));
		
		List<Bookmark> bookmarksList = bookmarks.getContent();
		
		BookmarkConvertCriteriaDTO convertCriteria = new BookmarkConvertCriteriaDTO();
		List<BookmarkDTO> bookmarkDTOs = this.convertBookmarksToBookmarkDTOs(bookmarksList,convertCriteria);
		
		BookmarkPageDTO bookmarkPageDTO = new BookmarkPageDTO();
		bookmarkPageDTO.setBookmarks(bookmarkDTOs);
		bookmarkPageDTO.setTotalElements(bookmarks.getTotalElements());
		return ResponseEntity.ok(bookmarkPageDTO);
	}

	public List<BookmarkDTO> convertBookmarksToBookmarkDTOs(List<Bookmark> bookmarks, BookmarkConvertCriteriaDTO convertCriteria) {
		
		List<BookmarkDTO> bookmarkDTOs = new ArrayList<BookmarkDTO>();
		
		for (Bookmark bookmark : bookmarks) {
			bookmarkDTOs.add(convertBookmarkToBookmarkDTO(bookmark,convertCriteria));
		}
		
		return bookmarkDTOs;

	}
	
	public BookmarkDTO convertBookmarkToBookmarkDTO(Bookmark bookmark, BookmarkConvertCriteriaDTO convertCriteria) {
		
		BookmarkDTO bookmarkDTO = new BookmarkDTO();

		bookmarkDTO.setBookmarkId(bookmark.getBookmarkId());
		
		return bookmarkDTO;
	}

	public ResultDTO updateBookmark(BookmarkDTO bookmarkDTO, RequestDTO requestDTO) {
		
		Bookmark bookmark = bookmarkDao.getById(bookmarkDTO.getBookmarkId());
		
		bookmark.setBookmarkId(ControllerUtils.setValue(bookmark.getBookmarkId(), bookmarkDTO.getBookmarkId()));

        bookmark = bookmarkDao.save(bookmark);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public BookmarkDTO getBookmarkDTOById(Integer bookmarkId) {
	
		Bookmark bookmark = bookmarkDao.getById(bookmarkId);
		
		BookmarkConvertCriteriaDTO convertCriteria = new BookmarkConvertCriteriaDTO();
		return(this.convertBookmarkToBookmarkDTO(bookmark,convertCriteria));
	}

}
