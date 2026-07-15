package com.parthivprojects.stayaura.strategy;

import com.parthivprojects.stayaura.entity.Inventory;

import java.math.BigDecimal;
public interface PricingStrategy {

    BigDecimal calculatePrice(Inventory inventory);
}
