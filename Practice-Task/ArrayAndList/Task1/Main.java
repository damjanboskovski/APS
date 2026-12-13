package ArrayAndList.Task1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static String format(int[] array, int arrLen){
        StringBuilder sb = new StringBuilder("{");
        for(int i = 0; i < arrLen; i++){
            if(i > 0){
                sb.append(", ");
            }
            sb.append(array[i]);
        }
        return sb.append("}").toString();
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arrLength = sc.nextInt();
        int[] arr = new int[arrLength];
        long sum = 0;

        for(int i = 0; i < arrLength; i++){
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        System.out.println(format(arr, arrLength));

        int[] newArr = new int[arrLength];
        int newArrLen = 0;
        double avg = (double)sum/arrLength;

        for(int i = 0; i < arrLength; i++){
            if(arr[i] >= avg){
                newArr[newArrLen++] = arr[i];
            }
        }

        System.out.println(format(newArr, newArrLen));
    }
}
