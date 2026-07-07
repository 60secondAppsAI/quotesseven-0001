package com.quotesseven.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseQuoteDTO {

	private Integer ownerId;

	private Integer quoteId;

	private Integer quoteStatus;
	
	private Integer nextOrPrevious;
}

