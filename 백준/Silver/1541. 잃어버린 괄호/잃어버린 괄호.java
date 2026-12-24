import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String input = br.readLine();

        int cur = 0;
        int target = 0;
        boolean flag = true; // true: +, false: -

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (c == '-' || c == '+') {
                cur += flag ? target : -target;
                target = 0;

                if (c == '-') {
                    flag = false;
                }
            } else {
                target = target * 10 + (c - '0');
            }
        }
        cur += flag ? target : -target;

        System.out.println(cur);
    }

}