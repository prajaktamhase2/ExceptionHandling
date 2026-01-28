
public class Exception8 {

	public static void main(String[] args) {
		try {
			System.out.println("Inside outer try");
			try {
				System.out.println("Inside inner try");
				System.out.println(10/0);
			}
			catch(ArithmeticException e) {
				System.out.println("Inside inner catch");
			}
			System.out.println("Outside inner try-catch");
		}
		catch(Exception e) {
			System.out.println("Inside outer catch");
		}
		finally {
			System.out.println("Inside outer finally");
		}
	}

}
