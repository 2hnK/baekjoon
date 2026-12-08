import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    static int N, T;
    static int minSum = 0;
    static int maxSum = 0;
    static int minBound = Integer.MIN_VALUE;
    static int maxBound = Integer.MIN_VALUE;
    static int[][] participants;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken()); // 참가자 수
        T = Integer.parseInt(st.nextToken()); // 술의 총량

        participants = new int[N][2];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            participants[i][0] = Integer.parseInt(st.nextToken());
            participants[i][1] = Integer.parseInt(st.nextToken());

            minBound = Math.max(minBound, participants[i][0]);
            maxBound = Math.max(maxBound, participants[i][1]);

            minSum += participants[i][0];
            maxSum += participants[i][1];
        }

        System.out.println(findLimit());
    }

    static int findLimit() {
        // 모든 사람이 기분 좋아지는 최소 술의 양보다 술(T)의 양이 적을 경우
        // 모두의 한계치를 넘는 술(T)의 양일 경우
        if (minSum > T || maxSum < T) {
            return -1;
        }

        int l = minBound;
        int r = maxBound;
        int ans = maxBound;

        while (l <= r) {
            int mid = l + (r - l) / 2;

            if (isPossible(mid)) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return ans;
    }

    static boolean isPossible(int s) {
        long sum = 0;
        for (int i = 0; i < N; i++) {
            int limit = Math.min(participants[i][1], s);
            sum += Math.max(participants[i][0], limit);
        }
        return sum >= T;
    }
}