import java.util.Scanner;
class InvalidCustomerException extends Exception{

	public InvalidCustomerException(String string) {
		// TODO Auto-generated constructor stub
	}
	
}

class Atm{
	private int acc=4545;
	private int pw=1234;
	
	int accountNo;
	int Password;
	
	public void input() {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Kindly Enter account number");
		accountNo=sc.nextInt();
		System.out.println("Kindly Enter the password");
		Password=sc.nextInt();
		}
	
	public void verify() throws InvalidCustomerException {
		if(acc==accountNo && pw==Password) {
			System.out.println("Proceed to withdraw cash");
		}
		else {
//			System.out.println("Ohh! Seems like Legend ? Whats the matter");
//			input();
//			verify();
			InvalidCustomerException ice=new InvalidCustomerException("Invalid Credentials!");
			System.out.println(ice.getMessage());
			throw ice;
			//throw new InvalidCustomerException("Invalid Credentials!")
			
	
			
			
			
		}
	}
}

class Bank{
	public void initiate() throws InvalidCustomerException {
		Atm atm =new Atm();
		try {
		atm.input();
		atm.verify();
		}
		catch(InvalidCustomerException ice) {
			System.out.println("Try Again!");
			try {
				atm.input();
				atm.verify();
			}
			catch(InvalidCustomerException ice2) {
				System.out.println("Try Again!");
				try {
					atm.input();
					atm.verify();
				}
				catch(InvalidCustomerException ice3) {
					System.out.println("Your a legend, Cannot be give any more chances");
				}
			}
		}
	}
}
public class Exception10 {

	public static void main(String[] args) throws InvalidCustomerException {
		Bank b = new Bank();
		b.initiate();

	}

}
