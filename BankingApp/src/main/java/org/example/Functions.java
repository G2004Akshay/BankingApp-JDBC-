package org.example;

import java.sql.*;

public class Functions {

    static void createCust(int id, String name,String password,double balance)throws Exception{
        Connection con= Jdbc.getConnection();
        Customer c=new Customer(id,name,password,balance);
        String sql1="insert into bankcustomer(cust_id,cust_name,cust_password,balance) values(?,?,?,?)";
        PreparedStatement ps=con.prepareStatement(sql1);
        ps.setInt(1,c.getId());
        ps.setString(2,c.getName());
        ps.setString(3, c.getPassword());
        ps.setDouble(4,c.getBalance());
        int update=ps.executeUpdate();
        if(update>0){
            System.out.println("Customer Account Created Successfully");
        }
        else{
            System.out.println("Failed to create customer account");
        }
        ps.close();
        con.close();
    }
    static void displayCust(int id)throws Exception{
        Connection con= Jdbc.getConnection();
        String sql1="select * from bankcustomer where cust_id=?";
        PreparedStatement ps=con.prepareStatement(sql1);
        ps.setInt(1,id);

        ResultSet rs=ps.executeQuery();
        rs.next();
        double balance = rs.getDouble(4);
        System.out.println("the balance of customer "+id+ " is " +balance);
        ps.close();
        con.close();
    }
    static void depositMoney(double amount, int id)throws Exception{
        Connection con= Jdbc.getConnection();
        String sql1="update bankcustomer set balance=balance + ? where cust_id=?";
        PreparedStatement ps=con.prepareStatement(sql1);
        ps.setDouble(1,amount);
        ps.setInt(2,id);

        int update=ps.executeUpdate();
        if(update>0){
            System.out.println("Balance Updated Successfully");
        }
        else{
            System.out.println("Failed to update balance");
        }
        ps.close();
        con.close();
    }
    static void withdrawtMoney(double amount, int id)throws Exception{
        Connection con= Jdbc.getConnection();
        String sql1="update bankcustomer set balance=balance - ? where cust_id=?";
        PreparedStatement ps=con.prepareStatement(sql1);
        ps.setDouble(1,amount);
        ps.setInt(2,id);

        int update=ps.executeUpdate();
        if(update>0){
            System.out.println("Balance Updated Successfully");
        }
        else{
            System.out.println("Failed to update balance");
        }
        ps.close();
        con.close();
    }
}

