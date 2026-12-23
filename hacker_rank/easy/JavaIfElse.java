package easy;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
Link: https://www.hackerrank.com/challenges/java-if-else/problem?isFullScreen=true
*/

public class JavaIfElse {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(
            new InputStreamReader(System.in)
        );
        int N = Integer.parseInt(bufferedReader.readLine().trim());
        boolean isEven = N % 2 == 0;
        boolean range6to20 = N >= 6 && N <= 20;
        boolean range1to5 = N >= 2 && N <= 5;
        if (!isEven || (isEven && range6to20)) {
            System.out.println("Weird");
        } else if (isEven && (range1to5 || N > 20)) {
            System.out.println("Not Weird");
        }
        bufferedReader.close();
    }
}
