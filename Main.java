package Online_Shopping_System;

import java.util.*;
public class Main {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		discount d=new discount();
//		Customer r=new Regular("Yogi",1000);
//		Customer p=new primier("Sandhya",2000);
//		r.Cal_discount();
//		p.Cal_discount();
		
		
		int choice;
		while(true)
		{
			System.out.println("----Customer service----");
			System.out.println("01:Regular Customer :");
			System.out.println("02:Primium Customer :");
			choice=sc.nextInt();
			switch(choice)
			{
			case 1: System.out.println("--- Welcome to Regular customer section---");
			        System.out.println("Enter the amount: ");
			        double amount=sc.nextDouble();
			        System.out.println("Enter the name: ");
			        String name=sc.nextLine();
			        sc.nextLine();
			        Customer R = new Regular(name,amount);
			        R.Cal_discount();
			        break;
			        
			case 2:System.out.println("--welcome to Primium customer section---");
			       System.out.println("Enter the amount: ");
			       double amount2 = sc.nextDouble();
			       sc.nextLine();
			       System.out.println("Enter the name: ");
			       String name2 = sc.nextLine();
			       Customer P=new primier(name2,amount2);
			       P.Cal_discount();
			       
			       break;
			       
			default:System.out.println("Enterd wrong choice bro..");    
			}
			
		}
	}
}
