package service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FineCalculator {

    private static final int FREE_DAYS = 7;
    private static final int FINE_PER_DAY = 5;

    public static int calculateFine(LocalDate issueDate, LocalDate returnDate) {

        long days = ChronoUnit.DAYS.between(issueDate, returnDate);

        if (days <= FREE_DAYS) {
            return 0;
        }

        return (int)(days - FREE_DAYS) * FINE_PER_DAY;
    }
}
