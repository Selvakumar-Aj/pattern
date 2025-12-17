import java.util.Scanner;

public class Q14 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter number of rows for half the diamond (e.g. 3): ");
		int n = sc.nextInt();

		// Upper half including middle
		for (int i = 1; i <= n; i++) {
			for (int s = 0; s < n - i; s++) System.out.print(" ");
			for (int st = 0; st < 2 * i - 1; st++) System.out.print("*");
			System.out.println();
		}

		// Lower half
		for (int i = n - 1; i >= 1; i--) {
			for (int s = 0; s < n - i; s++) System.out.print(" ");
			for (int st = 0; st < 2 * i - 1; st++) System.out.print("*");
			System.out.println();
		}

		sc.close();
	}
}
