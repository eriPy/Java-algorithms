package medium;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/*
Link: https://www.hackerrank.com/challenges/java-regex/problem?isFullScreen=true
*/

public class JavaRegex {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );
        List<String> inputs = new ArrayList<>();
        String line;
        while ((line = br.readLine()) != null) {
            inputs.add(line);
        }
        for (int i = 0; i < inputs.size(); i++) {
            String octet = "([0-9]{1,2}|[01][0-9]{2}|2[0-4][0-9]|25[0-5])";
            String ipFormat = octet + "\\." + octet + "\\." + octet + "\\." + octet;
            System.out.println(inputs
                .get(i)
                .matches(ipFormat)
            );
        }
        br.close();
    }
}
