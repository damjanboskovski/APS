package TechniqueForCreatingAlghorithms.Task6;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public  static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        ArrayList<Integer> arr = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int m = 0, max = Integer.MIN_VALUE;

        for(int i = 0; i < num; i++){
            int x = sc.nextInt();
            if(x >= max){
                max = x; arr.add(x);
            } else {
                int low = 0, high = arr.size();
                while(low < high){
                    int mid = (low + high)/2;
                    if(arr.get(mid) > x){
                        high = mid;
                    } else {
                        low = mid + 1;
                    }
                }
                int shift = arr.size() - low;
                sb.append(x).append(" ").append(shift).append("\n");
                m++;
            }
        }

        System.out.println(m);
        System.out.println(sb);
        sc.close();
    }
}
