package h2;

public class H2_main {

	static long[] speicher = new long[1000];

	public static void main(String[] args) {

		for (int i = 0; i < speicher.length; i++) {
			speicher[i] = -1;
		}
		
		
		benchmark (40);
	}

	public static long fibonacci(int n) {

		if (n == 0) {
			return 0;
		}

		if (n == 1) {
			return 1;
		}

		return fibonacci(n - 2) + fibonacci(n - 1);

	}

	public static long fibonacciCached (int n) {
		
		
		if (n == 0) {
			return 0;
		}

		if (n == 1) {
			return 1;
		}
		
		if (speicher[n] != -1)
        return speicher[n];
        
        speicher[n] = fibonacciCached(n - 2) + fibonacciCached(n - 1);
		return speicher[n];
	}

	public static long fibonacciSchleife (int n) {
		
		if (n == 0) return 0;
	    if (n == 1) return 1;

		long f1 = 1;
		long f2 = 1;
		long fnext = 1;
		
		for (int i = 2; i < n; i++) {
			fnext = f1 + f2;
			f1 = f2;
			f2 = fnext;
		}
		return fnext;
	}
	
	public static long benchmark (int n) {
		
		System.out.println ("Zahl: " + n);
		System.out.println ("Fibonacci-Zahl: " + fibonacci(n));
		long a =System.nanoTime();	
        fibonacci(n);
        long b =System.nanoTime();	
        System.out.println ("Elapsed nanoseconds (fibonacci): " + (b-a));
        
        long c =System.nanoTime();	
        fibonacciCached(n);
        long d =System.nanoTime();	
        System.out.println ("Elapsed nanoseconds (fibonacciCached): " + (d-c));
        
        long e =System.nanoTime();	
        fibonacciSchleife(n);
        long f =System.nanoTime();	
        System.out.println ("Elapsed nanoseconds (fibonacciSchleife): " + (f-e));
        
        return f-a;
	}
}