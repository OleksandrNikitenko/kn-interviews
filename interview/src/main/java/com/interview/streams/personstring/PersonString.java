package com.interview.streams.personstring;

import java.util.List;

@SuppressWarnings({"ResultOfMethodCallIgnored"})
public class PersonString {


    /**
     * Filter given list of persons to return a coma-separated list of adult person names (age 18+)
     * the names should be sorted in the alphabetical order
     * <br/>
     * Example input:
     * [("Roman", 33), ("Oleksandr", 41), ("Sergiush", 15), ("Nastasia", 18), ("Wladyslawa", 21), ("Valentyna", 12)],
     * <br/>
     * Example output:
     * "Nastasia,Oleksandr,Roman,Wladyslawa"
     *
     * @param persons List of Person objects to filter
     * @return Coma-separated string of adult person names
     */
    public static String getAdultsString(List<PersonPojo> persons) {
        return persons.stream()
                .sorted((p1, p2) -> p2.getName().compareTo(p1.getName()))
                .distinct()
                .peek(PersonPojo::getName)
                .map(p -> String.valueOf(p.getAge()))
                .reduce("", (x, y) -> x + "," + y);
    }


}
