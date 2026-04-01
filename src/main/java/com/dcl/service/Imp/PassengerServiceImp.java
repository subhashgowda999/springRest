package com.dcl.service.Imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dcl.entity.Passenger;
import com.dcl.feing.IrctcFeing;
import com.dcl.repo.PassengerRepo;
import com.dcl.request.PassengerRequest;
import com.dcl.request.TicketRequest;
import com.dcl.response.TicketResponse;
import com.dcl.service.PassangerService;
@Service
public class PassengerServiceImp implements PassangerService {
	
	@Autowired
	private PassengerRepo prepo;
	@Autowired
	private IrctcFeing ife;

	@Override
	public TicketResponse bookTicket(PassengerRequest request) {
		
		Passenger p=new Passenger();
		p.setPassengerName(request.getPassengerName());
		p.setMail(request.getMail());
		p.setPhone(request.getPhone());
		p=prepo.save(p);
		
		TicketRequest ticket=new TicketRequest();
		ticket.setPassangerId(p.getPassengerid());
		ticket.setPassangerName(p.getPassengerName());
		ticket.setFrom(request.getFrom());
		ticket.setTo(request.getTo());
		ticket.setTrainNum(request.getTrainNum());
		ticket.setJourneyDate(request.getJourneyDate());
		ticket.setAmount(request.getAmount());
		
		return ife.bookTicket(ticket);
	}

	@Override
	public TicketResponse getTicket(Integer ticketId) {
		
		return ife.getTicket(ticketId);
	}

}
