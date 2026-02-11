package com.interview.tests.logic.missingnum;

import com.interview.logic.missingnum.MissingNum;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MissingNumTest {


    /* TEST */


    @Test(dataProvider = "missing_num")
    public void test(List<Integer> input, int expectedNum) {
        Collections.shuffle(input);
        Assert.assertEquals(MissingNum.findMissingNumber(input), expectedNum);
    }


    /* TEST DATA PROVIDER */


    @DataProvider(name = "missing_num")
    public Object[][] missingNum() {
        return new Object[][]{
                {Stream.of(-2, -1, 0, 2, 3, 4, 5, 6, 7, 8, 9).collect(Collectors.toList()), 1},
                {Stream.of(-5, -3, -2, -1, 0, 1, 2, 3).collect(Collectors.toList()), -4},
                {Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 14, 15).collect(Collectors.toList()), 13},
                {Stream.of(-1, 1).collect(Collectors.toList()), 0},
                {Stream.of(0).collect(Collectors.toList()), 0},
                {Stream.of(-10, -9, -8, -7, -6, -4, -3, -2, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15).collect(Collectors.toList()), -5}
        };
    }


}
