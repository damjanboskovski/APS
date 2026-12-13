package TechniqueForCreatingAlghorithms.Task4;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int[] start = new int[num]; int[] end = new int[num];

        for(int i = 0; i < num; i++){
            start[i] = sc.nextInt();
            end[i] = sc.nextInt();
        }

        Arrays.sort(start); Arrays.sort(end);

        int i = 0, j = 0, current = 0, max = 0;

        while (i < num) {
            if(start[i] <= end[j]){
                current++; i++; max = Math.max(max, current);
            } else {
                current--; j++;
            }
        }

        System.out.println(max); sc.close();
    }
}
