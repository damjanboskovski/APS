package TechniqueForCreatingAlghorithms.Task7;

import java.util.Scanner;

public class Main {

    static int binarySearch(int[] arr, int low, int high, int m){
        if(low > high){ return -1; }

        int mid = low + (high - low)/2;
        if(arr[mid] == m){ return mid; }

        if(arr[mid] < m) { return binarySearch(arr, mid + 1, high, m); }
        return binarySearch(arr, low, mid -1, m);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int pos = binarySearch(arr, 0, n-1, m);
        if(pos == - 1){ System.out.println("Ne postoi"); }
        else {
            System.out.println(pos);
        }

        sc.close();
    }
}
