package easy;
/*
Link: https://www.hackerrank.com/challenges/java-stdin-and-stdout-1/problem?isFullScreen=true
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class JavaStdinAndStdoutI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1 = Integer.parseInt(sc.nextLine());
        int num2 = Integer.parseInt(sc.nextLine());
        int num3 = Integer.parseInt(sc.nextLine());
        List<Integer> nums = new ArrayList<>(List.of(num1, num2, num3));
        nums.forEach(System.out::println);
        sc.close();
    }
}
