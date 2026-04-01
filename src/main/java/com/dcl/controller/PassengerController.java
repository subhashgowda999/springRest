package com.dcl.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.dcl.request.PassengerRequest;
import com.dcl.response.TicketResponse;
import com.dcl.service.PassangerService;

@Controller
@RequestMapping("/mmt")
public class PassengerController {
	@Autowired
	private PassangerService pserv;
	@PostMapping("/book")
	public ResponseEntity<?> bookTicket(@RequestBody PassengerRequest request){
		TicketResponse response=pserv.bookTicket(request);
		return ResponseEntity.ok(response);
	}
	@GetMapping("/get/{ticketid}")
	public ResponseEntity<?> getTicket(@PathVariable Integer ticketid){
		TicketResponse response=pserv.getTicket(ticketid);
		return ResponseEntity.ok(response);
	}

}
