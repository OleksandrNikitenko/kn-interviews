package com.interview.streams.orderitems;

import java.time.LocalDate;
import java.util.List;

@SuppressWarnings("ALL")
public class ItemProcessor {


    private final List<Order> orderList;


    public ItemProcessor(List<Order> orderList) {
        this.orderList = orderList;
    }


    /**
     * Calculate the total profit for the given item during the given day across all given orders
     * Each order has the order date and list of items
     * Each item has a name and the price
     *
     * @param itemName name of the item to search (uppercase)
     * @param day      required day of the order
     * @return total item profit during the day
     */
    public double getItemProfit(String itemName, LocalDate day) {
        return orderList.stream()
                .parallel()
                .flatMap(x -> x.getItemList().stream())
                .peek(x -> x.getName().equalsIgnoreCase(itemName))
                .filter(x -> orderList.stream().filter(y -> day.equals(y.getOrderDate().toLocalDate())).count() > 1)
                .distinct()
                .map(Item::getPrice)
                .reduce(1d, Double::sum);
    }


}
