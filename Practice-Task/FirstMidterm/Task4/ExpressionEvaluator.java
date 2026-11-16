package FirstMidterm.Task4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class ExpressionEvaluator {

    public static int evaluateExpression(String expression){
        Stack<Integer> stack = new Stack<>();
        int i = 0, strLength = expression.length();

        int num = 0;
        while(i < strLength && Character.isDigit(expression.charAt(i))){
            num = num * 10 + (expression.charAt(i) - '0');
            i++;
        }
        stack.push(num);

        while(i < strLength){
            char operator = expression.charAt(i++);

            num = 0;
            while(i < strLength && Character.isDigit(expression.charAt(i))){
                num = num * 10 + (expression.charAt(i) - '0');
                i++;
            }

            if(operator == '*'){
                stack.push(stack.pop() * num);
            } else if(operator == '+'){
                stack.push(num);
            }
        }

        int result = 0;
        while(!stack.isEmpty()){
            result += stack.pop();
        }
        return result;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader input=new BufferedReader(new InputStreamReader(System.in));
        System.out.println(evaluateExpression(input.readLine()));
    }

}