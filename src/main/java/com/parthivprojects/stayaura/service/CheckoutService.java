package com.parthivprojects.stayaura.service;

import com.parthivprojects.stayaura.entity.Booking;

public interface CheckoutService {

    String getCheckoutSession(Booking booking, String successUrl, String failureUrl);

}
