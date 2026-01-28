import java.util.Scanner;

public class Exception1 {

	public static void main(String[] args) {
	//int void = 10; // compile time error
		
		System.out.println("Connection Established");
		try {
		
		Scanner scan= new Scanner(System.in);
		System.out.println("Kindly the numerator for division");
		int n=scan.nextInt();
		
		System.out.println("Kindly the denominator for division");
		int d=scan.nextInt();
		
		int res=n/d;
		
		System.out.println("Result is " + res);
		}
		catch(Exception e ) {
			System.out.println("Please enter non zero denominator");
		}// catch block only executed when there is a exception
		
		System.out.println("Connection Terminated");

	}

}

//Exception in thread "main" java.lang.ArithmeticException: / by zero
// at Exception2.main(Exception2.java:17)

