import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine()); // 보도블록 개수
        char[] blocks = new char[N];

        String str = br.readLine();
        for (int i = 0; i < N; i++) {
            blocks[i] = str.charAt(i);
        }

        int[] dp = new int[N];
        dp[0] = 0;
        for (int i = 1; i < N; i++) {
            dp[i] = Integer.MAX_VALUE;
        }

        for (int i = 1; i < N; i++) {
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < i; j++) {
                if (!canMove(blocks[j], blocks[i]))
                    continue;
                if (dp[j] == Integer.MAX_VALUE)
                    continue;
                int dist = dp[j] + (i - j) * (i - j);
                min = Math.min(min, dist);
            }

            dp[i] = min;
        }

        int res = dp[N - 1] == Integer.MAX_VALUE ? -1 : dp[N - 1];
        System.out.println(res);
    }

    static boolean canMove(char from, char to) {
        switch (from) {
            case 'B':
                return to == 'O';
            case 'O':
                return to == 'J';
            case 'J':
                return to == 'B';
            default:
                return false;
        }
    }

}