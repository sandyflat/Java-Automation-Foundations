/*
 Create a class BankAccount with private field balance. Add public methods 
deposit() and withdraw() to demonstrate encapsulation (balance should not be 
directly accessible).
*/
package com.sandyflat.javaautomationfoundations.OOPs.Basic.Question4;

public class BankAccount {
    
    // private field - cannot be accessed directly from outside this class
    // this is the CORE of encapsulation - hide the data
    private double balance;
    
    // constructor - set initial balance when account is created
    public BankAccount(double initialBalance){
        // validate initial balance - cannot start with negative balance
        if (initialBalance < 0){
            System.out.println("Initial balance cannot be negative. Setting to 0");
            this.balance = 0.0;
        } else {
            this.balance = initialBalance;
        }
    }
    
    // public method to deposit money
    // this is the CONTROLLED way to add money to balance
    public void deposit(double amount){
        if(amount <= 0){
            System.out.println("Deposit amount must be greater than 0");
            return;
        }
        
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
        System.out.println("New Balance: " + balance);
    }
    
    public void withdraw(double amount) {
        if(amount <= 0) {
            System.out.println("Withdrawl amount must be greater than 0");
            return;
        }
        
        if(amount > balance) {
            System.out.println("Insufficient balance");
            System.out.println("Available balance " + balance);
            return;
        }
        
        balance = balance - amount;
        System.out.println("Withdrawn: " + amount);
        System.out.println("Remaining balance: " + balance);
    }
    
    // getter method - the only controlled way to READ the balance
    // notice - there is NO setter for balance
    // because balance should only change through deposit() and withdraw()
    // not by directly setting it from outside
    public double getBalance(){
        return balance;
    }

}
