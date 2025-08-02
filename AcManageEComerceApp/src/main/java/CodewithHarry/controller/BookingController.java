package CodewithHarry.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import CodewithHarry.entity.Booking;

import CodewithHarry.service.BookingService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/booking")
@CrossOrigin(origins = "*")
public class BookingController {
	@Autowired
  private  BookingService bookingService;
	
	@PostMapping("/create/{userId}")
	public ResponseEntity<?> createBooking(
	    @PathVariable Long userId,
	    @RequestBody @Valid Booking booking) {
	    
	    try {
	        Booking created = bookingService.createBooking(userId, booking);
	        return ResponseEntity.status(HttpStatus.CREATED).body(created);
	    } catch (RuntimeException e) {
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
	    }
	}
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<Booking>> getUserBookings(@PathVariable Long userId){
		List<Booking>bookings = bookingService.getBookingByUser(userId);
	   if(bookings == null || bookings.isEmpty())
	   {return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	   
	   }
	   return ResponseEntity.ok(bookings);
	   
	}

	
	
}