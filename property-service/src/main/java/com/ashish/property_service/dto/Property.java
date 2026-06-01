package com.ashish.property_service.dto;

import java.util.List;

import lombok.Data;

@Data
public class Property {
	
	private int propertyId;
	private String propertyName;
	private int totalNoOfRooms;
	private int noOfBookedRooms;
	private int noOfVaccantRooms;
	private String propertyAddress;
	private List<Room> rooms;

}
