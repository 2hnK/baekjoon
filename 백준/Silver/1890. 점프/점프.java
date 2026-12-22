import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Main {

    static int N;
    static int[][] map;
    static long[][] dp;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());

        map = new int[N][N];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                map[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        dp = new long[N][N];
        for (int i = 0; i < N; i++) {
            Arrays.fill(dp[i], -1L);
        }
        long answer = search(N - 1, N - 1);
        System.out.println(answer);
    }

    public static long search(int r, int c) {
        if (r == 0 && c == 0)
            return 1;
        if (dp[r][c] != -1L)
            return dp[r][c];

        long res = 0L;
        for (int i = 1; i <= c; i++) { // 열 탐색
            if (map[r][c - i] == i) {
                res += search(r, c - i);
            }
        }

        for (int i = 1; i <= r; i++) { // 행 탐색
            if (map[r - i][c] == i) {
                res += search(r - i, c);
            }
        }

        return dp[r][c] = res;
    }

}