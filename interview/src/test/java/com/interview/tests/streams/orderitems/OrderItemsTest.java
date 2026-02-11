package com.interview.tests.streams.orderitems;

import com.interview.streams.orderitems.Item;
import com.interview.streams.orderitems.ItemProcessor;
import com.interview.streams.orderitems.Order;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class OrderItemsTest {


    /* TEST */


    @Test(dataProvider = "order_items")
    public void test(List<Order> orderList, String item, LocalDate day, double result) {
        Assert.assertEquals(new ItemProcessor(orderList).getItemProfit(item, day), result);
    }


    /* TEST DATA PROVIDER */


    @DataProvider(name = "order_items")
    public Object[][] data() {
        List<Order> orderList = List.of(
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0), Item.newItem("IPHONE 15 CASE - BLACK", 50.5)), LocalDateTime.now().minusDays(1)),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 GOLD", 650.0), Item.newItem("IPHONE 15 CASE - GOLD", 55.75)), LocalDateTime.now().plusDays(1)),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 PINK", 530.5)), LocalDateTime.now().minusHours(1)),
                Order.newOrder(List.of(Item.newItem("IPAD BLACK", 1550.0), Item.newItem("IPAD BLACK", 1550)), LocalDateTime.now().plusHours(2)),
                Order.newOrder(List.of(Item.newItem("AIRPODS PRO 2", 250), Item.newItem("IPHONE 15 BLACK", 550.0)), LocalDateTime.now().minusDays(2)),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0), Item.newItem("IPHONE 15 CASE - BLACK", 50.5)), LocalDateTime.now().minusDays(3)),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0), Item.newItem("IPHONE 15 CASE - BLACK", 50.5)), LocalDateTime.now().plusDays(2)),
                Order.newOrder(List.of(Item.newItem("IPHONE 14 BLUE", 450.0), Item.newItem("IPHONE 14 CASE - BLACK", 50.5)), LocalDateTime.now().plusDays(3)),
                Order.newOrder(List.of(Item.newItem("IPHONE 14 BLUE", 450.0), Item.newItem("IPHONE 14 CASE - BLACK", 50.5)), LocalDateTime.now().plusDays(3)),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0), Item.newItem("IPHONE 15 CASE - BLACK", 50.5)), LocalDateTime.now().minusMinutes(2)),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0), Item.newItem("IPHONE 15 CASE - BLACK", 50.5)), LocalDateTime.now().minusSeconds(100)),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0), Item.newItem("IPHONE 15 BLACK", 550.0)), LocalDateTime.now()),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0)), LocalDateTime.now()),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0), Item.newItem("IPHONE 15 CASE - BLACK", 50.5)), LocalDateTime.now()),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0)), LocalDateTime.now()),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0), Item.newItem("IPHONE 15 CASE - BLACK", 50.5)), LocalDateTime.now()),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0), Item.newItem("IPHONE 15 CASE - BLACK", 50.5)), LocalDateTime.now().minusDays(1)),
                Order.newOrder(List.of(Item.newItem("AIRPODS PRO 2", 250), Item.newItem("IPHONE 15 BLACK", 550.0)), LocalDateTime.now().minusDays(2)),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0), Item.newItem("IPHONE 15 CASE - BLACK", 50.5)), LocalDateTime.now().minusDays(1)),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0), Item.newItem("IPHONE 15 CASE - BLACK", 50.5)), LocalDateTime.now().minusDays(1)),
                Order.newOrder(List.of(Item.newItem("AIRPODS PRO 2", 250), Item.newItem("IPHONE 15 BLACK", 550.0)), LocalDateTime.now().minusSeconds(2)),
                Order.newOrder(List.of(Item.newItem("IPHONE 15 BLACK", 550.0)), LocalDateTime.now().minusDays(1))
        );


        return new Object[][]{
                {
                        orderList,
                        "IPHONE 15 BLACK",
                        LocalDate.now(),
                        4950.0
                },
                {
                        orderList,
                        "IPHONE 15 CASE - BLACK",
                        LocalDate.now().minusDays(1),
                        202.0
                },
                {
                        orderList,
                        "IPHONE 14 BLUE",
                        LocalDate.now().plusDays(10),
                        0
                },
                {
                        orderList,
                        "IPAD BLACK",
                        LocalDate.now(),
                        3100
                }
        };
    }


}
