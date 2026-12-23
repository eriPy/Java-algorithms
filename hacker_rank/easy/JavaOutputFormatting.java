package easy;
/*
Link: https://www.hackerrank.com/challenges/java-output-formatting/problem?isFullScreen=true
*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class JavaOutputFormatting {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(
            new InputStreamReader(System.in)
        );  
        String[] line1 = bf.readLine().split(" ");
        String[] line2 = bf.readLine().split(" ");
        String[] line3 = bf.readLine().split(" ");
        String str1 = line1[0];
        String str2 = line2[0];
        String str3 = line3[0];
        int n1 = Integer.parseInt(line1[1]);
        int n2 = Integer.parseInt(line2[1]);
        int n3 = Integer.parseInt(line3[1]);
        List<String> strs = new ArrayList<>(List.of(str1, str2, str3));
        List<Integer> ints = new ArrayList<>(List.of(n1, n2, n3));
        System.out.println("================================");
        for (int i = 0; i < strs.size(); i++) System.out.printf("%-15s%03d%n", strs.get(i), ints.get(i));
        System.out.println("================================");
        bf.close();
    }
}
