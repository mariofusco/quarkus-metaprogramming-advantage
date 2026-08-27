package org.quarkus.metaprogramming;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;

public class Person {
      private String firstName;
 
      @JsonProperty("familyName")
      private String lastName;
 
      private int age;

      @JsonUnwrapped
      private Address address;

      public int id = 0;

      public Person() {
      }
 
      public Person(String firstName, String lastName, int age, Address address) {
          this.firstName = firstName;
          this.lastName = lastName;
          this.age = age;
          this.address = address;
      }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Address getAddress() {
        return address;
    }

    public int getAge() {
        return age;
    }

    public int getId() {
        return id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setId(int id) {
        this.id = id;
    }
}