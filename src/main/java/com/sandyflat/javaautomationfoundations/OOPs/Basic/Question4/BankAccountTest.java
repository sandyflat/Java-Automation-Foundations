/*
 Create a class BankAccount with private field balance. Add public methods 
deposit() and withdraw() to demonstrate encapsulation (balance should not be 
directly accessible).
*/
package com.sandyflat.javaautomationfoundations.OOPs.Basic.Question4;

public class BankAccountTest {
    
    public static void main(String[] args) {
        // create account with initial balance 1000
        BankAccount account = new BankAccount(1000.0);
        System.out.println("Account created...");
        System.out.println("Opening balance: " + account.getBalance());
        System.out.println("----------");
        
        account.deposit(500.0);
        System.out.println("---------");
        
        account.withdraw(200.0);
        System.out.println("---------");
        
        account.withdraw(5000.0);
        System.out.println("---------");
        
        account.deposit(-100.0);
        System.out.println("----------");
        
        System.out.println("Final balance: " + account.getBalance());
    }

}
