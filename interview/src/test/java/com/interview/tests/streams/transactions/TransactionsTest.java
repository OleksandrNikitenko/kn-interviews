package com.interview.tests.streams.transactions;

import com.interview.streams.transactions.Transaction;
import com.interview.streams.transactions.TransactionProcessor;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class TransactionsTest {


    /* TEST */


    @Test(dataProvider = "transactions")
    public void test(List<Transaction> transactions, LocalDate day, double result) {
        Assert.assertEquals(new TransactionProcessor(transactions).getAmountByDay(day), result);
    }


    /* TEST DATA PROVIDER */


    @DataProvider(name = "transactions")
    public Object[][] data() {
        List<Transaction> transactionList = List.of(
                Transaction.newForTest(LocalDateTime.now().minusMinutes(10), LocalDateTime.now(), 155.5, true),
                Transaction.newForTest(LocalDateTime.now().minusMinutes(20), LocalDateTime.now(), 20000.5, true),
                Transaction.newForTest(LocalDateTime.now().minusMinutes(30), LocalDateTime.now(), 100, true),
                Transaction.newForTest(LocalDateTime.now().minusMinutes(40), LocalDateTime.now(), 50, true),
                Transaction.newForTest(LocalDateTime.now().minusMinutes(50), LocalDateTime.now(), 75.1, true),
                Transaction.newForTest(LocalDateTime.now().minusSeconds(60), LocalDateTime.now(), 155.5, false),
                Transaction.newForTest(LocalDateTime.now().minusSeconds(70), LocalDateTime.now(), 154.5, false),
                Transaction.newForTest(LocalDateTime.now().minusSeconds(80), LocalDateTime.now(), 153.5, false),
                Transaction.newForTest(LocalDateTime.now().minusSeconds(90), LocalDateTime.now(), 152.5, false),
                Transaction.newForTest(LocalDateTime.now().minusSeconds(100), LocalDateTime.now(), 151.5, false),
                Transaction.newForTest(LocalDateTime.now().minusDays(2), LocalDateTime.now().minusDays(1), 100.5, true),
                Transaction.newForTest(LocalDateTime.now().minusDays(2), LocalDateTime.now().minusDays(1), 50.5, true),
                Transaction.newForTest(LocalDateTime.now().minusDays(2), LocalDateTime.now().minusDays(1), 200, true),
                Transaction.newForTest(LocalDateTime.now().minusDays(2), LocalDateTime.now().minusDays(1), 300, true),
                Transaction.newForTest(LocalDateTime.now().minusDays(2), LocalDateTime.now().minusDays(1), 150, false),
                Transaction.newForTest(LocalDateTime.now().minusDays(2), LocalDateTime.now().minusDays(1), 170, false),
                Transaction.newForTest(LocalDateTime.now().minusDays(2), LocalDateTime.now().minusDays(1), 180, false)
        );


        return new Object[][]{
                {
                        transactionList,
                        LocalDate.now(),
                        20381.1
                },
                {
                        transactionList,
                        LocalDate.now().minusDays(1),
                        651
                },
                {
                        transactionList,
                        LocalDate.now().minusDays(10),
                        0
                }
        };
    }


}
