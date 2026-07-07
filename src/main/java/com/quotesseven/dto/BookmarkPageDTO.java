package com.quotesseven.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class BookmarkPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<BookmarkDTO> bookmarks;
}





