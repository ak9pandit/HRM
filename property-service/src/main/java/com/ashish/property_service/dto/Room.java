package com.ashish.property_service.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Room {
	
	
	private int roomId;
	private int roomNo;
	private double roomRent;
	private boolean isVaccant;
	private String roomBookedByPersonName;
	private LocalDateTime roomBookedOnDate;
	private LocalDateTime roomVaccantOnDate;
	private String roomBookedByOwnerName;
	private double dueAmount;
	private double bookedAmount;
	private String comments;

}
