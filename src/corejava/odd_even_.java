package corejava;
import java.util.Scanner;

public class odd_even_ {
public static void main (String [] args) {
	Scanner ss = new Scanner (System.in);
	System.out.println("Enter a number:");
	int ii = ss.nextInt();

	if(ii %2 == 0 ){
	System.out.println("even");
	}
	else {
	System.out.println("odd");
	}

}
}
