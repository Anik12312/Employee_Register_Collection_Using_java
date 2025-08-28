
package com.Collection1.wipro;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
public class Employee {
     
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter the no of employee:");
			int no=sc.nextInt();
			ArrayList<People>al=new ArrayList<>();
			for(int i=0;i<no;i++) {
				int d=i;
				d +=1;
				System.out.println("Enter Employee"+d+"Details:");
				sc.nextLine();
				System.out.println("Enter FirstName:");
				String fn=sc.nextLine();
				System.out.println("Enter LastName:");
				String ln=sc.nextLine();
				System.out.println("Enter the mobile:");
				long mb=sc.nextInt();
				sc.nextLine();
				System.out.println("Enter the email:");
				String em=sc.nextLine();
				System.out.println("Enter the address:");
				String add=sc.nextLine();
				al.add(new People(fn,ln,mb,em,add));
			}
			 // Sort by first name
			al.sort(Comparator.comparing(People::getFirst_Name));
			
			System.out.println("Employee List:");
			System.out.println("FirstName"+"\t\t"+"SecondName"+"\t\t"+"MobileNumber"+"\t\t"+"Email"+"\t\t"+"Address");
			for(People p:al) {
				System.out.println(p.getFirst_Name()+"\t"+p.getLast_Name()+"\t"+p.getMobile()+"\t"+p.getEmail()+"\t"+p.getAddress());
			}
		}
	}

}
