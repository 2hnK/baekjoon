import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    static int[][] map;
    static BufferedReader br;
    static StringTokenizer st;

    public static void main(String[] args) throws Exception {
        br = new BufferedReader(new InputStreamReader(System.in));
        st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        map = new int[N][M];

        for (int i = 0; i < N; i++) {
            String line = br.readLine();
            for (int j = 0; j < M; j++) {
                if (line.charAt(j) == 'B')
                    map[i][j] = 1;
                else
                    map[i][j] = 0;
            }
        }

        int res = Integer.MAX_VALUE;
        for (int i = 0; i <= N - 8; i++) {
            for (int j = 0; j <= M - 8; j++) {
                int res_white = search(i, j, 0);
                int res_black = search(i, j, 1);
                res = Math.min(res, Math.min(res_black, res_white));
            }
        }

        System.out.println(res);
    }

    static int search(int r, int c, int start) throws Exception {
        int res = 0;
        for (int i = r; i < r + 8; i++) {
            for (int j = c; j < c + 8; j++) {
                int color = map[i][j];
                if ((i + j) % 2 == 0) {
                    if (color != start) {
                        res++;
                    }
                } else {
                    if (color != (start + 1) % 2) {
                        res++;
                    }
                }
            }
        }

        return res;
    }

}