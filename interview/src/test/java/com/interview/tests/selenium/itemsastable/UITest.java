package com.interview.tests.selenium.itemsastable;

import com.interview.tests.selenium.BaseUITest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@SuppressWarnings("JavadocLinkAsPlainText")
public class UITest extends BaseUITest {


    /**
     * Navigate to the 'https://www.saucedemo.com/' web page.
     * Login in to the website with the following credentials: standard_user / secret_sauce
     * After the login you should be redirected to the 'https://www.saucedemo.com/inventory.html' page
     * The task is to collect all the displayed products (6 items) as Product(name, price) objects (the class is provided)
     * After objects collection - print them in the ascending order by price
     * <br/>
     * 'driver' variable is available in the test
     */
    @Test
    public void test() {
        final String url = "https://www.saucedemo.com/";
        final String username = "standard_user";
        final String password = "secret_sauce";
        List<Product> productList = new ArrayList<>();

        // TODO
        // TODO
        // TODO

        for (Product product : productList.stream().sorted().collect(Collectors.toList())) {
            System.out.println(product);
        }
    }


    @AllArgsConstructor
    @Getter
    @ToString
    public static class Product implements Comparable<Product> {


        private final String name;
        private final double price;


        @Override
        public int compareTo(Product other) {
            return Double.compare(this.price, other.price);
        }


    }


}
