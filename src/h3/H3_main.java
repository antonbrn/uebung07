package h3;

public class H3_main {

	public static void main(String[] args) {
		Mensch a = new Mensch();
		a.setName("Elsa");
		a.setGebJahr(2006);
		a.setAlter();
		
		System.out.println("Name: " + a.name + "\n" 
				+ "Geburtsjahr: " + a.gebJahr + "\n" 
				+ "Alter: " + a.alter);
	}
}
