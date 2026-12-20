package FirstMidterm.Task3;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Bus {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());

        br.close();

        int min = (N + M - Math.min(N, M)) * 100;
        int max = (N + M - (M > 0 ? 1 : 0)) * 100;

        System.out.println(min + "\n" + max);

    }
}
