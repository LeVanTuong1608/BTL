package com.example.myapp.library.service;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BorrowServiceTest {
    private final BorrowService borrowService = new BorrowService();

    @Test
    void calculateFineReturnsZeroWhenReturnedOnTime() {
        double fine = borrowService.calculateFine(LocalDate.now(), LocalDate.now().plusDays(7));
        assertEquals(0.0, fine);
    }

    @Test
    void calculateFineCountsOverdueDays() {
        double fine = borrowService.calculateFine(LocalDate.now().plusDays(3), LocalDate.now());
        assertEquals(15000.0, fine);
    }
}
