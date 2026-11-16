package FirstMidterm.Task3;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Bus {

    public static void main(String[] args) throws Exception {
        int i,j,k;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int M = Integer.parseInt(br.readLine());

        br.close();

        int minPaidPrice = Math.max(N, M) * 100;
        int maxPaidPrice = (N + M - (M > 0 ? 1 : 0)) * 100;

        System.out.print(minPaidPrice + "\n" + maxPaidPrice);
    }

}
