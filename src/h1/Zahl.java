package h1;

public class Zahl {

	public int num = 1;
	public boolean even = false;
	public boolean small = false;
	public boolean positive = false;

	public Zahl() {

	}

	public void setEven() {
		if (num % 2 == 0) {
			even = true;
		} else {
			even = false;
		}
	}

	public void setSmall() {
		if (num < 100) {
			small = true;
		} else {
			small = false;
		}
	}

	public void setPositive() {
		if (num > 0) {
			positive = true;
		} else {
			positive = false;
		}
	}

}
