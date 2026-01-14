package h3;

public class H3_main {
	public static void main(String[] args) {

		int[] a = { 5, 8, 3, 1, 6, 56, 3, 8, 6, 2};
		int[] sortiert = mergeSort(a);

		for (int x : sortiert) {
			System.out.print(x + " ");
		}

	}

	public static int[] mergeSort(int[] a) {
		if (a.length <= 1) {
			return a;
		}

		int mitte = a.length / 2;

		int[] linkeListe = new int[mitte];
		int[] rechteListe = new int[a.length - mitte];

		for (int i = 0; i < mitte; i++) {
			linkeListe[i] = a[i];
		}
		for (int i = mitte; i < a.length; i++) {
			rechteListe[i - mitte] = a[i];
		}

		linkeListe = mergeSort(linkeListe);
		rechteListe = mergeSort(rechteListe);

		return merge(linkeListe, rechteListe);
	}

	public static int[] merge(int[] listeA, int[] listeB) {

		int[] ergebnis = new int[listeA.length + listeB.length];

		int a = 0;
		int b = 0;
		int e = 0;

		while (a < listeA.length && b < listeB.length) {

			if (listeA[a] <= listeB[b]) {
				ergebnis[e++] = listeA[a++];
			} else {
				ergebnis[e++] = listeB[b++];
			}
		}

		while (a < listeA.length) {
			ergebnis[e++] = listeA[a++];
		}

		while (b < listeB.length) {
			ergebnis[e++] = listeB[b++];
		}

		return ergebnis;
	}

}
