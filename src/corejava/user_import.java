package corejava;
import java.util.Scanner;

public class user_import {
public static void main (String [] args) {
	Scanner ne = new Scanner(System.in);
	System.out.print("enter the bru:");
	int age = ne.nextInt();	

if(age>=18) {
	System.out.println("greater");
}

else {
	System.out.println("not so greater");
}
 Scanner jr = new Scanner(System.in);
 System.out.print("print marks value  ");
 int marks = jr.nextInt();

if(marks>=75) {
	System.out.println("distinction");
}
	else if (marks>50) {
		System.out.println("mediocre");
	}
		else if(marks<=35) {
			System.out.println("fail"+"hello ");
			
		}
		
		
	}

	
}

