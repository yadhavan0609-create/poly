package MethodOverriding;

import java.util.Scanner;

public class StudentMarks {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
System.out.println("Enter the Student name:");
String name = sc.nextLine();
System.out.println("Enter the math mark:");
	int math= sc.nextInt();
	System.out.println("Enter the English mark:");
	int english= sc.nextInt();
	System.out.println("Enter the Science mark:");
int science= sc.nextInt();

int Total = math + english + science;
long average = Total/3;

System.out.println("Name:"+ name);
System.out.println("Total marks:"+ Total);
System.out.println("Average Mark:" + average);
}
}
4