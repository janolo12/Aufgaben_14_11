package h2;

public class H2_main {
	public static void main(String[] args) {
		boolean x = true, y = false;
		boolean a = true, b = false, c = true;
		int input = 1;

		switch (input) {
		case 10:
		case 11:
			x = true;
			break;
		default:
			x = false;

		}
		switch (input) {
		case 1:
		case 11:
			y = true;
			break;
		default:
			y = false;
		}
		a = x && y;
		b = x || y;
		c = !y;
	}

}
