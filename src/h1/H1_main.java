package h1;

public class H1_main {

	public static void main(String[] args) {
		Zahl a = new Zahl();
		a.setEven();
		a.setSmall();
		a.setPositive();
		System.out.println("Zahl: " + a.num + "\n" 
				+ "Even: " + a.even + "\n" 
				+ "Small: " + a.small + "\n" 
				+ "Positive: " + a.positive);
	}
	
}
 