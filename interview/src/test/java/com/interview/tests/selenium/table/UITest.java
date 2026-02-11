package com.interview.tests.selenium.table;

import com.interview.tests.selenium.BaseUITest;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings({"MismatchedQueryAndUpdateOfCollection", "JavadocLinkAsPlainText", "RedundantOperationOnEmptyContainer"})
public class UITest extends BaseUITest {


    /**
     * Navigate to the 'https://the-internet.herokuapp.com/tables' web page
     * Select any of 2 tables
     * Collect Last Name, First Name and Email address for all rows in selected table
     * Create Customer List from the collected data
     * 'driver' variable is available in the test
     */
    @Test
    public void test() {
        final String url = "https://the-internet.herokuapp.com/tables";
        final String lastNameHeader = "Last Name";
        final String firstNameHeader = "First Name";
        final String emailHeader = "Email";
        List<Customer> customerList = new ArrayList<>();


        // TODO
        // TODO
        // TODO

        for (Customer customer : customerList) {
            System.out.println(customer);
        }
    }

    /* Example Customer Class */

    static class Customer {


        private final String fistName;
        private final String lastName;
        private final String email;


        public Customer(String fistName, String lastName, String email) {
            this.fistName = fistName;
            this.lastName = lastName;
            this.email = email;
        }


        @Override
        public String toString() {
            return "Customer{" +
                    "fistName='" + fistName + '\'' +
                    ", lastName='" + lastName + '\'' +
                    ", email='" + email + '\'' +
                    '}';
        }


    }


}
