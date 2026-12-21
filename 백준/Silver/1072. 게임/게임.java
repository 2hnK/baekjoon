import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    static long X;
    static long Y;
    static long winRate;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        X = Long.parseLong(st.nextToken()); // 게임 횟수
        Y = Long.parseLong(st.nextToken()); // 이긴 게임

        winRate = Y * 100 / X;

        System.out.println(search());
    }

    public static int search() {
        long low = 1;
        long high = 1000000000;
        long mid = (low + high) / 2;

        long res = -1;
        while (low <= high) {
            long cur = (Y + mid) * 100 / (X + mid);

            if (cur > winRate) { // 승률이 올랐을 때
                res = (res == -1) ? res = mid : Math.min(res, mid);
                high = mid - 1;
            } else { // 승률이 오르지 않았을 때
                low = mid + 1;
            }
            mid = (low + high) / 2;
        }

        return (int) res;
    }

}