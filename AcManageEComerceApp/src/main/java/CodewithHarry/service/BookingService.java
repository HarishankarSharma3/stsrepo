package CodewithHarry.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import CodewithHarry.entity.Booking;
import CodewithHarry.entity.User;
import CodewithHarry.repo.BookingRepository;
import CodewithHarry.repo.UserRepository;

@Service
public class BookingService {

	@Autowired
	private BookingRepository bookingRepository;

	@Autowired
	private UserRepository userRepository;
	
	public Booking createBooking(Long userId,Booking booking) {
		
		User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
		booking.setUser(user);
		return bookingRepository.save(booking);
	}
	
	public List<Booking> getBookingByUser(Long userId)
	{
	return bookingRepository.findByUser_Id(userId);	
	}
	
}
