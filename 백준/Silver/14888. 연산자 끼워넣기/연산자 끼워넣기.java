import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    static int[] nums, oper;
    static int N;
    static int MAX, MIN;
    static final int OPERATOR_TYPE = 4;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine()); // 수의 개수

        StringTokenizer st = new StringTokenizer(br.readLine());
        nums = new int[N];
        for (int i = 0; i < N; i++) {
            nums[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        oper = new int[OPERATOR_TYPE]; // {+, -, ×, ÷}
        for (int i = 0; i < OPERATOR_TYPE; i++) {
            oper[i] = Integer.parseInt(st.nextToken());
        }

        MAX = Integer.MIN_VALUE;
        MIN = Integer.MAX_VALUE;

        search(0, nums[0]);
        System.out.println(MAX);
        System.out.println(MIN);
    }

    static void search(int depth, int val) {
        if (depth == N - 1) {
            MAX = Math.max(MAX, val);
            MIN = Math.min(MIN, val);
            return;
        }

        for (int i = 0; i < OPERATOR_TYPE; i++) {
            if (oper[i] <= 0)
                continue;

            oper[i]--;
            switch (i) {
                case 0:
                    search(depth + 1, val + nums[depth + 1]);
                    break;
                case 1:
                    search(depth + 1, val - nums[depth + 1]);
                    break;
                case 2:
                    search(depth + 1, val * nums[depth + 1]);
                    break;
                case 3:
                    search(depth + 1, val / nums[depth + 1]);
                    break;
                default:
                    break;
            }

            oper[i]++;
        }
    }
}