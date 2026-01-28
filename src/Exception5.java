class Alien{
	public void alpha() {
		beta();
	}
	public void beta() {
		alpha();
	}
}
public class Exception5 {

	public static void main(String[] args) {
		Alien a = new Alien();
		a.beta();
		
		

	}

}
