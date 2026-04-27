package org.example;

public class Person {
    private String name;
    private int id;
    private int phoneNumber;
    public Person(String name,int id, int phoneNumber){
        this.phoneNumber = phoneNumber;
        this.name = name;
        this.id = id;
    }
    // Gets
    public String getName(){return name;}
    public int getId(){return id;}
    public int getPhoneNumber(){return phoneNumber;}
    // Sets
    public void setName(String name){this.name = name;}
    public void setId(int id){this.id = id;}
    public void setPhoneNumber(int PhoneNumber){this.phoneNumber = PhoneNumber;}
}
