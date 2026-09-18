package corejava;
import java.util.Scanner;
public class VTU_CGPA_SAMPLE_1{

public static void main(String [] args) {
	System.out.println("hello this is vijay sudarshan practicing the core java fundamentals");
	
	Scanner v = new Scanner(System.in);
	System.out.println("ENTER THE CGPA--");
	double vtu =v.nextDouble();
	
	if (vtu > 7) {
	    System.out.println("First Class with Distinction");
	}
	else if (vtu >= 6) {
	    System.out.println("First Class");
	}
	else if (vtu >= 5) {
	    System.out.println("Second Class");
	}
	else if (vtu >= 4) {
	    System.out.println("Pass Class");
	}
	else {
	    System.out.println("Fail Class");
	}
	
	
	
	
}

	
}