package HackerRank.Intro;

import java.util.Scanner;

public class JavaStdinStdoutTwo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter inputs: ");

        int i = scan.nextInt();
        double d = scan.nextDouble();

        scan.nextLine(); // clears leftover newline

        String s = scan.nextLine();

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);

        scan.close();
    }
}