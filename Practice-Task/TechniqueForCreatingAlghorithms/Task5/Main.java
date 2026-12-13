package TechniqueForCreatingAlghorithms.Task5;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();

        int[] pos = new int[n];
        for(int i = 0; i < n; i++){
            pos[i] = sc.nextInt();
        }
        Arrays.sort(pos);

        int covered = 0, i = 0, cnt = 0;
        while(covered < m){
            int best = -1;
            while(i < n && pos[i] <= covered + 3){
                best = pos[i];
                i++;
            }
            if(best == -1 || best + 2 <= covered){
                System.out.println(-1); sc.close(); return;
            }
            covered = best + 2;
            cnt++;
        }

        System.out.println(cnt); sc.close();
    }
}
