package h2;

public class H2_main {

	public static void main(String[] args) {
		int[] p = {3, 4, 35, 7, 3, 6, 78};
		int[] q = {3, 4, 35, 7, 3, 6, 78};
		System.out.println("" + java.util.Arrays.toString(change(p, q, 8, 7)));
	}

	public static int[] change(int[] a, int[] b, int start, int end) {
		
		if (end > start) {
			if (end > a.length) {
				return new int[0];
			}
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
