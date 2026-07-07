package com.quotesseven.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.quotesseven.domain.Bookmark;
import com.quotesseven.dto.BookmarkDTO;
import com.quotesseven.dto.BookmarkSearchDTO;
import com.quotesseven.dto.BookmarkPageDTO;
import com.quotesseven.dto.BookmarkConvertCriteriaDTO;
import com.quotesseven.service.GenericService;
import com.quotesseven.dto.common.RequestDTO;
import com.quotesseven.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface BookmarkService extends GenericService<Bookmark, Integer> {

	List<Bookmark> findAll();

	ResultDTO addBookmark(BookmarkDTO bookmarkDTO, RequestDTO requestDTO);

	ResultDTO updateBookmark(BookmarkDTO bookmarkDTO, RequestDTO requestDTO);

    Page<Bookmark> getAllBookmarks(Pageable pageable);

    Page<Bookmark> getAllBookmarks(Specification<Bookmark> spec, Pageable pageable);

	ResponseEntity<BookmarkPageDTO> getBookmarks(BookmarkSearchDTO bookmarkSearchDTO);
	
	List<BookmarkDTO> convertBookmarksToBookmarkDTOs(List<Bookmark> bookmarks, BookmarkConvertCriteriaDTO convertCriteria);

	BookmarkDTO getBookmarkDTOById(Integer bookmarkId);



	
}
