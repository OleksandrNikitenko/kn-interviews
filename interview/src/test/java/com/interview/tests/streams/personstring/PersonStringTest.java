package com.interview.tests.streams.personstring;

import com.interview.streams.personstring.PersonPojo;
import com.interview.streams.personstring.PersonString;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

public class PersonStringTest {


    /* TEST */


    @Test(dataProvider = "person_string")
    public void test(List<PersonPojo> personList, String result) {
        Assert.assertEquals(PersonString.getAdultsString(personList), result);
    }


    /* TEST DATA PROVIDER */


    @DataProvider(name = "person_string")
    public Object[][] persons() {
        return new Object[][]{
                {
                        List.of(PersonPojo.getInstance("Roman", 33), PersonPojo.getInstance("Oleksandr", 41), PersonPojo.getInstance("Sergiush", 15), PersonPojo.getInstance("Nastasia", 18), PersonPojo.getInstance("Wladyslawa", 21), PersonPojo.getInstance("Valentyna", 12), PersonPojo.getInstance("Roman", 33)),
                        "Nastasia,Oleksandr,Roman,Roman,Wladyslawa"
                },
                {
                        List.of(PersonPojo.getInstance("Roman", 17), PersonPojo.getInstance("Oleksandr", 16)),
                        ""
                },
                {
                        List.of(PersonPojo.getInstance("Roman", 18), PersonPojo.getInstance("Oleksandr", 19)),
                        "Oleksandr,Roman"
                }
        };
    }


}
