/*
Create a class Employee with fields id, name, salary. Add a constructor and 
a method displayInfo() to print details.
*/
package com.sandyflat.javaautomationfoundations.OOPs.Basic.Question1;

public class Employee {
    private int id;
    private String name;
    private double salary;
    
    public Employee(int id, String name, double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    
    public void displayInfo(){
        System.out.println("ID: " + id);
        System.out.println("name: " + name);
        System.out.println("salary: " + salary);
    }
    
    public static void main(String[] args){
        Employee employee1 = new Employee(1,"sandip", 10000);
        employee1.displayInfo();
        
        Employee employee2 = new Employee(2,"chapain", 1000);
        employee2.displayInfo();
    }

}
