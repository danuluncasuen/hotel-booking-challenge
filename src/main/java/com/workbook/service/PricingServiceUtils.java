package com.workbook.service;

import com.workbook.service.model.RoomType;

import java.math.BigDecimal;

public class PricingServiceUtils {

    public static BigDecimal getDefaultPricePerNight(RoomType type) {
        switch (type) {
            case SINGLE -> {
                return BigDecimal.valueOf(0.5);
            }
            case DOUBLE -> {
                return BigDecimal.valueOf(1);
            }
            case SUITE -> {
                return BigDecimal.valueOf(1.5);
            }
            default -> {
                return BigDecimal.ZERO;
            }
        }
    }

}
