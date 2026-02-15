import java.util.Scanner;

public class BasicLogicToolkit {

    static void evenOdd(int n) {
        System.out.println(n % 2 == 0 ? "Even" : "Odd");
    }

    static String reverse(String s) {
        String r = "";
        for (int i = s.length() - 1; i >= 0; i--)
            r += s.charAt(i);
        return r;
    }

    static int arraySum(int[] a) {
        int sum = 0;
        for (int x : a) sum += x;
        return sum;
    }

    static String grade(double p) {
        if (p >= 90) return "A";
        else if (p >= 75) return "B";
        else if (p >= 60) return "C";
        else if (p >= 40) return "D";
        else return "Fail";
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter number: ");
            evenOdd(sc.nextInt());

            sc.nextLine();
            System.out.print("Enter string: ");
            System.out.println("Reversed: " + reverse(sc.nextLine()));

            System.out.print("Enter array size: ");
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
            System.out.println("Array Sum: " + arraySum(a));

            System.out.print("Enter 3 marks: ");
            double p = (sc.nextInt() + sc.nextInt() + sc.nextInt()) / 3.0;
            System.out.println("Grade: " + grade(p));
        }
    }
}
