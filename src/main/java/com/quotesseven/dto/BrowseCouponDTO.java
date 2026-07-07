package com.quotesseven.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCouponDTO {

	private Integer ownerId;

	private Integer couponId;

	private Integer couponStatus;
	
	private Integer nextOrPrevious;
}

