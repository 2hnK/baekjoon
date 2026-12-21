import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    static int N; // 주전자 수
    static int K; // 친구들의 수
    static int max;
    static int[] pots;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        max = Integer.MIN_VALUE;
        pots = new int[N];
        for (int i = 0; i < N; i++) {
            pots[i] = Integer.parseInt(br.readLine());
            max = Math.max(max, pots[i]);
        }

        System.out.println(search());
    }

    public static int search() {
        long low = 1;
        long high = max;
        long mid = (low + high) / 2;

        long res = 0;
        while (low <= high) {
            if (canSplit(mid)) {
                res = Math.max(res, mid);
                low = mid + 1;
            } else {
                high = mid - 1;
            }
            mid = (low + high) / 2;
        }

        return (int) res;
    }

    public static boolean canSplit(long capacity) {
        long count = 0;
        for (int pot : pots) {
            count += pot / capacity;
        }

        return count >= K;
    }

}