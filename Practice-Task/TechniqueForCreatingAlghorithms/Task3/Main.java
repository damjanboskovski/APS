package TechniqueForCreatingAlghorithms.Task3;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        double[][] tasks = new double[num][2];

        for (int i = 0; i < num; i++) {
            tasks[i][0] = sc.nextDouble();
            tasks[i][1] = sc.nextDouble();
        }

        Arrays.sort(tasks, (a, b) -> Double.compare(b[1] / b[0], a[1] / a[0]));

        double remainingHours = 40, earnings = 0;

        for (int i = 0; i < num && remainingHours > 0; i++) {
            double time = tasks[i][0];
            double money = tasks[i][1];

            if (time <= remainingHours) {
                earnings += money;
                remainingHours -= time;
            } else {
                earnings += money * (remainingHours / time);
                remainingHours = 0;
            }
        }

        if(earnings == Math.floor(earnings)){
            System.out.println((long) earnings);
        } else {
            System.out.println(earnings);
        }
        sc.close();
    }
}
