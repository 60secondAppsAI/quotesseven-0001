package com.quotesseven.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseBookmarkDTO {

	private Integer ownerId;

	private Integer bookmarkId;

	private Integer bookmarkStatus;
	
	private Integer nextOrPrevious;
}

