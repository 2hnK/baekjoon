import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int N = Integer.parseInt(br.readLine()); // 에너지 드링크 수

        st = new StringTokenizer(br.readLine());
        long sum = 0;
        long max = Integer.MIN_VALUE;
        for (int i = 0; i < N; i++) {
            long cur = Integer.parseInt(st.nextToken());
            sum += cur;
            max = Math.max(max, cur);
        }

        sum -= max;
        double half = sum / 2.;
        double res = half + max;

        System.out.println(res);
    }

}
