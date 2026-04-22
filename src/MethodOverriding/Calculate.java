package MethodOverriding;

import java.util.Scanner;

public class Calculate {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
	    System.out.print("Enter your name: ");
        String name = sc.nextLine();

  
        System.out.print("Enter your city: ");
        String city = sc.nextLine();

      
        System.out.print("Enter your salary: ");
        double salary = sc.nextDouble();

               System.out.println("\n--- User Details ---");
        System.out.println("Name: " + name);
        System.out.println("City: " + city);
        System.out.println("Salary: " + salary);
        
	}
	}
	

