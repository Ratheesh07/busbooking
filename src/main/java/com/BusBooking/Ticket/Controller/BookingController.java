package com.BusBooking.Ticket.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.BusBooking.Ticket.Model.BookingPojo;
import com.BusBooking.Ticket.Service.BookingService;


@RestController
@RequestMapping("/user")
public class BookingController {
	@Autowired
	BookingService bookingService;
	
	@PostMapping("/register")
	public BookingPojo saveUser (@RequestBody BookingPojo BookingDTO) {
		bookingService.saveDetails(BookingDTO);
		return BookingDTO;
	}
	
	@GetMapping("/get")
	public ResponseEntity<List<BookingPojo>> getUserDetails(){
		List<BookingPojo> user = bookingService.getUserDetails();
		return new ResponseEntity<List<BookingPojo>>(user, HttpStatus.ACCEPTED);
	}
	
	@GetMapping("/get/{id}")
	public ResponseEntity<BookingPojo>getUserDetailsbyID(@PathVariable Integer id){
		BookingPojo bookingPojo = bookingService.getUserDetailsbyID(id);
		return new ResponseEntity<BookingPojo>(bookingPojo, HttpStatus.ACCEPTED);
	}
	
	@PutMapping("/update/{id}")
	public BookingPojo updateUserDetails(@PathVariable Integer id, @RequestBody BookingPojo BookingDTO) {
		return bookingService.updateUserDetails(id, BookingDTO);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteRecord(@PathVariable Integer id){
		bookingService.deleteRecord(id);
		return new ResponseEntity<String>("Record Deleted Successfully", HttpStatus.ACCEPTED);
	}
	@PostMapping("/login")
	public String login (@RequestBody BookingPojo credential) {
		BookingPojo existingcred = bookingService.login(credential.getMobileNumber(),credential.getPassword());
		return (existingcred !=null)?"Login SucessFully":"Invalid credential";
	}
}
