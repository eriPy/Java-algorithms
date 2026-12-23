package easy;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
Link: https://www.hackerrank.com/challenges/java-stdin-stdout/problem?isFullScreen=true
*/

public class JavaStdinAndStdoutII {
    public static void main(String[] args) throws IOException {
        BufferedReader bf = new BufferedReader(
            new InputStreamReader(System.in)
        );
        int i = Integer.parseInt(bf.readLine().trim());
        double d = Double.parseDouble(bf.readLine().trim());
        String s = bf.readLine();
        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);
        bf.close();
    }
}
