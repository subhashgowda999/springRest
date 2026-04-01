package com.dcl.request;

import java.time.LocalDate;

import lombok.Data;

@Data
public class TicketRequest {
	private Integer passangerId;
	private String passangerName;
	private String from;
	private String to;
	private String trainNum;
	private LocalDate journeyDate;
	private Double amount;

}
