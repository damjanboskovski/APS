package TechniqueForCreatingAlghorithms.Task8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();

        int[] arr = new int[n];
        int sum = 0;
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
            sum += arr[i];
        }
        Arrays.sort(arr);

        ArrayList<Integer> bins = new ArrayList<>();
        for(int i = n - 1; i >= 0; i--){
            int t = arr[i];
            boolean placed = false;
            for(int j = 0; j < bins.size(); j++){
                if(bins.get(j) >= t){
                    bins.set(j, bins.get(j) - t);
                    placed = true;
                    break;
                }
            }
            if(!placed){
                bins.add(8 - t);
            }
        }

        int days = (bins.size() + m - 1) / m;
        int free = days * m * 8 - sum;
        System.out.println(days + " " + free); sc.close();

    }
}
