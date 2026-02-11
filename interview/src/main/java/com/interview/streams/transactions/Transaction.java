package com.interview.streams.transactions;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@Getter
@ToString
public class Transaction {


    private final UUID from;
    private final UUID to;
    private final LocalDateTime startDate;
    private final LocalDateTime endDate;
    private final double amount;
    private final boolean successful;


    public static Transaction newForTest(LocalDateTime startDate, LocalDateTime endDate, double amount, boolean successful) {
        return new Transaction(UUID.randomUUID(), UUID.randomUUID(), startDate, endDate, amount, successful);
    }


}
