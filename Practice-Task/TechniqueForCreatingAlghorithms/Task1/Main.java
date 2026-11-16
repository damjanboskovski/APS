package TechniqueForCreatingAlghorithms.Task1;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int[] arrayList = new int[num];

        for(int i = 0; i < num; i++){
            arrayList[i] = sc.nextInt();
        }

        Arrays.sort(arrayList);

        StringBuilder sb = new StringBuilder();
        for(int i = num - 1; i >= 0; i--){
            sb.append(arrayList[i]);
        }

        System.out.println(sb.toString());
        sc.close();
    }
}
