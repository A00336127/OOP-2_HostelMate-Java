package com.hostelmate.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public final class DateTimeUtil {
    private DateTimeUtil() {
    }

    public static LocalDate today() {
        return LocalDate.now();
    }

    public static LocalDateTime currentRequestTime() {
        return LocalDateTime.now();
    }

    public static Period waitingPeriod(LocalDate requestDate, LocalDate allocationDate) {
        return Period.between(requestDate, allocationDate);
    }

    public static ZonedDateTime currentTimeInIreland() {
        return ZonedDateTime.now(ZoneId.of("Europe/Dublin"));
    }
}
