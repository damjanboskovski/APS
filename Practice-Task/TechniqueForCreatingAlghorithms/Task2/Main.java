package TechniqueForCreatingAlghorithms.Task2;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int[] arrivalTime = new int[num], departTime = new int[num];

        for(int i = 0; i < num; i++){ arrivalTime[i] = sc.nextInt(); departTime[i] = sc.nextInt(); }

        Arrays.sort(arrivalTime); Arrays.sort(departTime);

        int currentPlatform = 0, maxPlatform = 0, pointerArrival = 0, pointerDepart = 0;

        while(pointerArrival < num && pointerDepart < num){
            if(arrivalTime[pointerArrival] <= departTime[pointerDepart]){
                currentPlatform++; pointerArrival++;
                if(currentPlatform > maxPlatform){ maxPlatform = currentPlatform; }
            } else { currentPlatform--; pointerDepart++; }
        }

        System.out.println(maxPlatform); sc.close();
    }
}
