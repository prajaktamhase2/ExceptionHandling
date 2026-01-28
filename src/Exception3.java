import java.util.Scanner;

class Alpha{
	public void calc() throws ArithmeticException{
		System.out.println(" Alpha Connection Established");
		
		
		Scanner scan= new Scanner(System.in);
		try {
		System.out.println("Kindly the numerator for division");
		int n=scan.nextInt();
		
		System.out.println("Kindly the denominator for division");
		int d=scan.nextInt();
		
		int res=n/d;
		
		System.out.println("Result is " + res);
		}
		catch(ArithmeticException e) {
			System.out.println("Enter non zero number for denominator");
			throw e;
		}
		finally{
		System.out.println("Alpha Connection Terminated");
	}
}
}
class Beta{
	public void disp() {
		System.out.println("Beta connection established");
		Alpha a=new Alpha();
		a.calc();
		System.out.println("Beta connection terminated");
	}
	
}
public class Exception3 {

	public static void main(String[] args) {
	         System.out.println("Main connection established");
             Beta b=new Beta();
             b.disp();
             System.out.println("Main connection terminated");
	}

}
