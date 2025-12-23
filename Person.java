package BankDetails;
import java.util.Scanner;

public class Person {
    
   String name,mobile,address;
   Scanner sc=new Scanner(System.in);
   
   public Person(String n,String m,String a)
   {
       name=n;
       mobile=m;
       address=a;
   }
   
   public Person()
   {
       System.out.print("\nEnter the Name :");
       name=sc.nextLine();
        
       System.out.print("Enter the Mobile :");
       mobile=sc.nextLine();
        
       System.out.print("Enter the Address :");
       address=sc.nextLine();
         
 }
  
   @Override
   public String toString()
   {
   return String.format("Name : %s, Mobile : %s, Address : %s",name,mobile,address);    
   }
   
    public static void main(String[]agrs)
    {
        
        Person p=new Person("Abhisek","9559618602","Bhadohi");
        System.out.print(p);
      
        Person p1=new Person();
        System.out.print(p1);  
        
    }   
}
