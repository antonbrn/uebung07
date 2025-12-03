package h2;

public class H2_main {

	public static void main(String[] args) {
		int[] p = {34};
		int[] q = {34};
		System.out.println("" + java.util.Arrays.toString(change(p, q, 0, 1)));
	}

	public static int[] change(int[] a, int[] b, int start, int end) {
		
		if (end > start) {
			if (java.util.Arrays.compare(a, b) != 0) {
				int[] c = new int[a.length];
				for (int i = 0; i < c.length; i++) {
					c[i] = a[i];
				}
				return c;
			} else {
				java.util.Arrays.sort(a);
				int[] c = new int[end - start];
				for (int i = start; i < end; i++) {
					c[i - start] = a[i];
				}
				return c;
			}
		}
		return new int[0];
	}
}
