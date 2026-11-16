package TechniqueForCreatingAlghorithms.Task3;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    static class Task implements Comparable<Task>{
        int time, profit;
        double ratio;

        public Task(int time, int profit){
            this.time = time;
            this.profit = profit;
            this.ratio = (double)profit / time;
        }

        @Override
        public int compareTo(Task other) {
            return Double.compare(other.ratio, this.ratio);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        Task[] tasks = new Task[num];
        for(int i = 0; i < num; i++){
            int time = sc.nextInt();
            int profit = sc.nextInt();
            tasks[i] = new Task(time, profit);
        }

        Arrays.sort(tasks);

        double totalProfit = 0;
        int remainingHours = 40;

        for(int i = 0; i < num; i++){
            if(remainingHours == 0){
                break;
            }
            if(tasks[i].time <= remainingHours){
                totalProfit += tasks[i].profit;
                remainingHours -= tasks[i].time;
            } else {
                totalProfit += tasks[i].ratio * remainingHours;
                remainingHours = 0;
            }
        }

        if(totalProfit == (int)totalProfit){
            System.out.println((int) totalProfit);
        } else {
            System.out.println(totalProfit);
        }
    }
}
