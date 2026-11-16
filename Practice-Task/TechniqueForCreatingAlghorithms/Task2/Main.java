package TechniqueForCreatingAlghorithms.Task2;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int[] arrivalTime = new int[num];
        int[] departTime = new int[num];

        for(int i = 0; i < num; i++){
            arrivalTime[i] = sc.nextInt();
            departTime[i] = sc.nextInt();
        }

        Arrays.sort(arrivalTime);
        Arrays.sort(departTime);

        int currentPlatform = 0, maxPlatforms = 0;
        int pointerArrival = 0, pointerDeparting = 0;

        while(pointerArrival < num && pointerDeparting < num){
            if(arrivalTime[pointerArrival] <= departTime[pointerDeparting]){
                currentPlatform++;
                pointerArrival++;
                if(currentPlatform > maxPlatforms){
                    maxPlatforms = currentPlatform;
                }
            } else {
                currentPlatform--;
                pointerDeparting++;
            }
        }

        System.out.println(maxPlatforms);
        sc.close();
    }
}
