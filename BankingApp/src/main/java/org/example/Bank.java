package org.example;
import java.sql.Connection;
import java.util.*;
class Bank{
    static Scanner s=new Scanner(System.in);
    public static void main(String[] args)throws Exception{
        double balance=0;
        int id;
        double amount;
        boolean isRunning=true;
        int choice;
        while(isRunning){
            System.out.println("Banking Application");
            System.out.println("0. Create");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. exit");
            System.out.println("Enter choice");
            choice=s.nextInt();

            switch(choice){
                case 0:
                    System.out.println("Enter customer id");
                    id=s.nextInt();
                    s.nextLine();
                    System.out.println("Enter customer name");
                    String name=s.nextLine();
                    System.out.println("Enter customer password");
                    String password=s.nextLine();
                    balance=1000;
                    Functions.createCust(id,name,password,balance);
                    break;
                case 1:
                    System.out.println("balance");
                    System.out.println("Enter the customer id");
                    id=s.nextInt();
                    Functions.displayCust(id);
                    break;
                case 2:
                    System.out.println("Deposit");
                    System.out.println("Enter customer id");
                    id=s.nextInt();
                    System.out.println("Enter the amount to be deposited");
                    amount=s.nextDouble();
                    if(amount<0){
                        System.out.println("Enter a valid amount");
                        break;
                    }
                    Functions.depositMoney(amount,id);
                    break;
                case 3:
                    System.out.println("Withdraw");
                    System.out.println("Enter customer id");
                    id=s.nextInt();
                    System.out.println("Enter the amount to be withdrawn");
                    amount=s.nextDouble();
                    if(amount<0){
                        System.out.println("Enter a valid amount");
                        break;
                    }
                    Functions.withdrawtMoney(amount,id);
                    break;
                case 4:
                    isRunning=false;
                    break;
                default:
                    System.out.print("Invalid option");
            }
        }

    }
}
