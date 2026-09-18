package corejava;
import java.util.Scanner;
public class odd_even_ {
public static void main (String [] args ) {
	System.out.println("odd or even number detector");
	Scanner ss = new Scanner(System.in);
	int ii = ss.nextInt();

if (ii % 2 == 0 ) {
System.out.println("even number");
	
}
else {
	System.out.println("odd number");
	
}

Scanner si = new Scanner (System.in);
int oo = si.nextInt();
System.out.println("Enter second number:");
if(oo%2==0) {
	System.out.println("even:1");
}
else {
	System.out.println("odd:1");
}

Scanner xx =  new Scanner (System.in);
int xxxx = xx.nextInt();
System.out.println("enter val:");
if (xxxx >18) {
	System.out.println("hello");
}
else {
	System.out.println("nope");
}
	
}
	
}