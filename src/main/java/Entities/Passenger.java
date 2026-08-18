package Entities;

import Enums.Gender;

public class Passenger {

    //private String passengerId;
    private final String name;
    private final int age;
    private final Gender gender;

public Passenger(String name, int age, Gender gender)
{
    this.name=name;
    this.age=age;
    this.gender=gender;
}
    public String getName()
    {
        return name;
    }

    public int getAge()
    {
        return age;
    }

    public Gender getGender()
    {
        return gender;
    }

    @Override
    public String toString()
    {
        return "Passenger Name: " + name +
                ", Age: " + age +
                ", Gender: " + gender;
    }

}