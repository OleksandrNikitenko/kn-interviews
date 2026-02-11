package com.interview.streams.transactions;

import com.interview.streams.orderitems.Item;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@Getter
public class TransactionProcessor {


    private final List<Transaction> transactions;


    /**
     * Calculate the total amount of all successful transactions for the given day
     * Each transaction has amount, end date and the indicator of success
     *
     * @param day required day
     * @return total amount of all successful transactions for the given day
     */
    public double getAmountByDay(LocalDate day) {
        return 0d;
    }


}
