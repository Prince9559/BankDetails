package BankDetails;
import java.util.Scanner;

public class BankAccount extends Person{
    
    int account_no,balance;
    Scanner sc=new Scanner(System.in);
    
    public BankAccount(String n,String m,String a,int acc,int b)
    {
        super(n,m,a);
        account_no=acc;
        balance=b;
    }
    
//    public BankAccount()
//    {
//        System.out.print("Enter the Account_Number :");
//        account_no=sc.nextInt();
//        
//        System.out.print("Enter the Balance :");
//        balance=sc.nextInt();
//         
//    }
    
    public void deposit()
    {
        System.out.print("\nEnter the Deposite :");
        int amount=sc.nextInt();
        
        if(amount>=1)
        balance=balance+amount;
        else
        System.out.print("Not desposite Rupees\n");
        
    }
    
    public void withdrawal()
    {
        System.out.print("\nEnter the Withdrawal :");
        int amount=sc.nextInt();
        
        if(amount>=1)
        balance=balance-amount;
        else
        System.out.print("Not Withdrawal Rupees\n");
        
    }
    
    @Override
    public String toString()
    {
        return String.format("%s, Account : %s ,Balance : %s",super.toString(),account_no,balance);
    }
    
    public static void main(String[]agrs)
    {
        BankAccount b=new BankAccount("Raj","9559718909","Bhadohi",2020202,20000);
        System.out.print(b);
        
        b.deposit();
        System.out.print(b);
        
        b.withdrawal();
        System.out.print(b);
        
//        BankAccount b1=new BankAccount();
//        System.out.print(b1);
    }
}


//package CarBooking;
//import java.util.Scanner;
//
//public class Car {
//
//    String carName;  // Ek car ka naam hi rakho, 10 variable ki zarurat nahi
//
//    public Car() {
//        Scanner s = new Scanner(System.in);
//        System.out.print("Enter Car Name : ");
//        carName = s.nextLine();
//    }
//
//    @Override
//    public String toString() {
//        return carName;
//    }
//}
