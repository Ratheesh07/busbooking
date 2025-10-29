package com.BusBooking.Ticket.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BusBooking.Ticket.Model.BookingPojo;
import com.BusBooking.Ticket.Repository.BookingRepository;
@Service
public class BookingService {
	
	@Autowired
	BookingRepository bookingRepository;

	public void saveDetails(BookingPojo BookingDTO) {
		// TODO Auto-generated method stub
		bookingRepository.save(BookingDTO);
		
	}

	public List<BookingPojo> getUserDetails() {
		// TODO Auto-generated method stub
		//List<BookingPojo> details = bookingRepository.findAll();
		return bookingRepository.findAll();
	}

	public BookingPojo getUserDetailsbyID(Integer id) {
		Optional<BookingPojo>bookingOptional = bookingRepository.findById(id);
		return bookingOptional.get();
	}

	public BookingPojo updateUserDetails(Integer id, BookingPojo BookingDTO) {
		BookingPojo bookingPojo = bookingRepository.findById(id).orElse(null);
		//if(existEmployee != null) {
		if(bookingPojo != null) {
			//existEmployee.setEmployeeID(employeeDto.getEmployeeID());
			bookingPojo.setMobileNumber(BookingDTO.getMobileNumber());
			bookingPojo.setName(BookingDTO.getName());
			bookingPojo.setAge(BookingDTO.getAge());
			bookingPojo.setGender(BookingDTO.getGender());
			bookingPojo.setEmail(BookingDTO.getEmail());
			return bookingRepository.save(bookingPojo);}
			//existEmployee.setEmployeeName(employeeDto.getEmployeeName());
			
			//existEmployee.setSalary(employeeDto.getSalary());
			//return employeeDAO.save(existEmployee);
		
		return null;
		
		
	}

	public void deleteRecord(Integer id) {
		bookingRepository.deleteById(id);
		
	}

	public BookingPojo login(Integer mobileNumber, String password) {
		BookingPojo user = bookingRepository.findById(mobileNumber).orElse(null);
		if(user!=null && user.getPassword().equals(password)) {
			return user;
		}else {
		return null;}
	}}
		

	


