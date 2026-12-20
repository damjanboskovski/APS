package FirstMidterm.Task5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;


public class card_trick {
    public static int count(int N){
        Queue<Integer> deck = new LinkedList<Integer>();
        for(int i = 1; i <= 51; i++){
            deck.add(i);
        }

        int shuffles = 0;
        while(deck.peek() != N){
            Stack<Integer> stack = new Stack<Integer>();

            for(int i = 0; i < 7; i++){
                stack.push(deck.poll());
            }

            while(!stack.isEmpty()){
                deck.add(stack.pop());
                deck.add(deck.poll());
            }
            shuffles++;
        }

        return shuffles;
    }

    public static void main(String[] args) throws NumberFormatException, IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in) );
        System.out.println(count(Integer.parseInt(br.readLine())));
    }

}