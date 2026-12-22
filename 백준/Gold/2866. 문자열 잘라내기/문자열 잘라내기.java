import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.StringTokenizer;

public class Main {

    static int R, C, answer;
    static char[][] chars;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        R = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        chars = new char[R][C];
        for (int i = 0; i < R; i++) {
            String line = br.readLine();
            for (int j = 0; j < C; j++) {
                chars[i][j] = line.charAt(j);
            }
        }

        HashSet<String> set = new HashSet<>();

        int low = 1;
        int high = R - 1;
        answer = 0;
        while (low <= high) {
            int row = (low + high) / 2;
            set.clear();

            boolean hasDuplicate = false;
            for (int j = 0; j < C; j++) {
                StringBuilder sb = new StringBuilder();
                for (int i = row; i < R; i++) {
                    sb.append(chars[i][j]);
                }

                String str = sb.toString();
                if (!set.add(str)) {
                    hasDuplicate = true;
                    break;
                }
            }

            if (hasDuplicate) {
                high = row - 1;
            } else {
                answer = row;
                low = row + 1;
            }

        }

        System.out.println(answer);
    }

}