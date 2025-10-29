package com.BusBooking.Ticket.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BusBooking.Ticket.Model.BookingPojo;
@Repository
public interface BookingRepository extends JpaRepository<BookingPojo, Integer>{
	

}
