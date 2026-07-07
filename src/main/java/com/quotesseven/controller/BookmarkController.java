package com.quotesseven.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.quotesseven.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.quotesseven.domain.Bookmark;
import com.quotesseven.dto.BookmarkDTO;
import com.quotesseven.dto.BookmarkSearchDTO;
import com.quotesseven.dto.BookmarkPageDTO;
import com.quotesseven.service.BookmarkService;
import com.quotesseven.dto.common.RequestDTO;
import com.quotesseven.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/bookmark")
@RestController
public class BookmarkController {

	private final static Logger logger = LoggerFactory.getLogger(BookmarkController.class);

	@Autowired
	BookmarkService bookmarkService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Bookmark> getAll() {

		List<Bookmark> bookmarks = bookmarkService.findAll();
		
		return bookmarks;	
	}

	@GetMapping(value = "/{bookmarkId}")
	@ResponseBody
	public BookmarkDTO getBookmark(@PathVariable Integer bookmarkId) {
		
		return (bookmarkService.getBookmarkDTOById(bookmarkId));
	}

 	@RequestMapping(value = "/addBookmark", method = RequestMethod.POST)
	public ResponseEntity<?> addBookmark(@RequestBody BookmarkDTO bookmarkDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = bookmarkService.addBookmark(bookmarkDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/bookmarks")
	public ResponseEntity<BookmarkPageDTO> getBookmarks(BookmarkSearchDTO bookmarkSearchDTO) {
 
		return bookmarkService.getBookmarks(bookmarkSearchDTO);
	}	

	@RequestMapping(value = "/updateBookmark", method = RequestMethod.POST)
	public ResponseEntity<?> updateBookmark(@RequestBody BookmarkDTO bookmarkDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = bookmarkService.updateBookmark(bookmarkDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
