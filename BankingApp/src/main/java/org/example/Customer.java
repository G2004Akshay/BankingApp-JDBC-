package org.example;

public class Customer {
    private int id;
    private String name;
    private String password;
    private double balance;
    public Customer(int id, String name, String password, double balance){
        this.id=id;
        this.name=name;
        this.password=password;
        this.balance=balance;
    }
    //getters
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getPassword(){
        return password;
    }
    public double getBalance() {
        return balance;
    }
    //setters

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
