package Entities;

import Enums.Gender;

import java.util.ArrayList;
import java.util.List;

public class User
{
  private String name;
  private int age;
  private  String password;
  private String hashPassword ;
  private String emailId;
  private Gender gender;
  private List<Passenger>passengers;


  public User(String name,
              int age,
              String password,
              String emailId,
              Gender gender)
  {
    this.name = name;
    this.age = age;
    this.password = password;
    this.emailId = emailId;
    this.gender = gender;
    this.passengers=new ArrayList<>();

  }

  public String getEmailId() {
    return this.emailId;
  }
  public String getPassword()
  {
    return this.password;
  }
  public List<Passenger> getPassengers()
  {
    return this.passengers;
  }


}


