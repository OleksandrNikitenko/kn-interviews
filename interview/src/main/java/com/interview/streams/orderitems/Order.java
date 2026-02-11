package com.interview.streams.orderitems;

import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Getter
@ToString
public class Order {


    private final String orderID;
    private final String customerID;
    private final LocalDateTime orderDate;
    private final List<Item> itemList;


    private Order(List<Item> itemList, LocalDateTime date) {
        this.orderID = "O-" + UUID.randomUUID();
        this.customerID = "C-" + UUID.randomUUID();
        this.orderDate = Objects.requireNonNullElseGet(date, LocalDateTime::now);
        this.itemList = itemList;
    }


    public static Order newOrder(List<Item> itemList, LocalDateTime dateTime) {
        return new Order(itemList, dateTime);
    }


    public static Order newOrder(List<Item> itemList) {
        return new Order(itemList, null);
    }


}
