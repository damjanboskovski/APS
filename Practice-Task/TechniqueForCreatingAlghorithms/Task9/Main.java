package TechniqueForCreatingAlghorithms.Task9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();

        if(m > 9 * n || (m == 0 && n > 1) || m < 0){
            System.out.println("Ne postoi"); sc.close(); return;
        }

        int[] arr = new int[n];
        int remaining = m;

        for(int i = n - 1; i >= 0; i--){
            int d = Math.min(9, remaining - 1);
            if(d < 0){ d = 0; }
            arr[i] = d;
            remaining -= d;
        }

        arr[0] = remaining;
        StringBuilder sb = new StringBuilder();
        for(int d : arr){
            sb.append(d);
        }
        System.out.println(sb); sc.close();
    }
}
