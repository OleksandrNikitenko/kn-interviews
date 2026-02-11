package com.interview.tests.logic.palindrome;

import com.interview.logic.palindrome.PalindromeNum;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PalindromeNumTest {


    /* TEST */


    @Test(dataProvider = "palindrome_num")
    public void test(int input, boolean result) {
        Assert.assertEquals(PalindromeNum.isPalindrome(input), result, "Input: " + input);
    }


    /* TEST DATA PROVIDER */


    @DataProvider(name = "palindrome_num")
    public Object[][] palindromeNum() {
        return new Object[][]{
                {0, true},
                {1, true},
                {12, false},
                {123, false},
                {12321, true},
                {50000005, true},
                {50000004, false},
        };
    }


}
