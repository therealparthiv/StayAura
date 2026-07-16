package com.parthivprojects.stayaura.service;

import com.parthivprojects.stayaura.dto.BookingDto;
import com.parthivprojects.stayaura.dto.BookingRequest;
import com.parthivprojects.stayaura.dto.GuestDto;
import com.parthivprojects.stayaura.dto.HotelReportDto;
import com.parthivprojects.stayaura.entity.enums.BookingStatus;
import com.stripe.model.Event;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface BookingService {

    BookingDto initialiseBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<Long> guestIdList);

    String initiatePayments(Long bookingId);

    void capturePayment(Event event);

    void cancelBooking(Long bookingId);

    BookingStatus getBookingStatus(Long bookingId);

    List<BookingDto> getAllBookingsByHotelId(Long hotelId);

    HotelReportDto getHotelReport(Long hotelId, LocalDate startDate, LocalDate endDate);

    List<BookingDto> getMyBookings();
}
