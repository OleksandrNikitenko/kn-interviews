package com.interview.streams.personstring;

import java.util.Objects;

public class PersonPojo {


    String name;
    int age;


    PersonPojo(String name, int age) {
        this.name = name;
        this.age = age;
    }


    public String getName() {
        return name;
    }


    public int getAge() {
        return age;
    }


    public static PersonPojo getInstance(String name, int age) {
        return new PersonPojo(name, age);
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        PersonPojo that = (PersonPojo) o;

        if (age != that.age) return false;
        return Objects.equals(name, that.name);
    }


    @Override
    public int hashCode() {
        int result = name != null ? name.hashCode() : 0;
        result = 31 * result + age;
        return result;
    }


}
