import java.util.Scanner;

class UnderAgeException extends Exception
{
	public 	UnderAgeException(String msg) 
	{
		super(msg);
	}
}
class OverAgeException extends Exception
{
	public 	OverAgeException(String msg) 
	{
		super(msg);
	}
}

class Applicant
{
	int age ;
	public void input() 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Kindly Enter your age");	// TODO Auto-generated method stub
		age=scan.nextInt();
	}
	
	public void verify() throws UnderAgeException, OverAgeException
	{
		if(age>=18 && age<=60) 
		{
			System.out.println("Proceed with License Application");
		}
		else if(age<18)
		{
			UnderAgeException uae=new UnderAgeException("Have Patience Kiddo! Your time will come");
			System.out.println(uae.getMessage());
			throw uae;
		}
		else
		{
			OverAgeException oae=new OverAgeException("Have Patience Kiddo! Your time will come");
			System.out.println(oae.getMessage());
			throw oae;
		}
	}
}
class RTO
{
	public void initiate() 
	{
		Applicant app=new Applicant();
		app.input();
//		try {
//			app.verify();
//		}catch(UnderAgeException e) {
//			e.printStackTrace();
//		}catch(OverAgeException e) {
//			e.printStackTrace();
//		}
//		
	    try 
	    {
	    	app.input();
	    	app.verify();
	    }
		catch (UnderAgeException|OverAgeException e) 
	    {
			System.out.println("Try Again!");
			try 
			{
				app.input();
				app.verify();
				
			}
			catch(UnderAgeException | OverAgeException e1) 
			{
				System.out.println("	You're Blocked to app foe license due to age related restrictions");
		}
	}
}
}
public class ExceptionLincenceApplication
{

	public static void main(String[] args)
	{
		System.out.println("License Application");
		  RTO rto=new RTO();
		  rto.initiate();
	}

}

