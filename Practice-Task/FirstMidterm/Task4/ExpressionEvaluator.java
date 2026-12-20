package FirstMidterm.Task4;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class ExpressionEvaluator {

    public static int evaluateExpression(String expression){
        expression = expression.replaceAll("\\s+", "");

        Stack<Integer> stack = new Stack<>();
        int i = 0, n = expression.length();
        char op = '+';

        while(i < n){
            int num = 0;
            while(i < n && Character.isDigit(expression.charAt(i))){
                num = num * 10 + (expression.charAt(i) - '0');
                i++;
            }
            if(op == '*'){
                stack.push(stack.pop() * num);
            } else {
                stack.push(num);
            }

            if(i < n){
                op = expression.charAt(i);
                i++;
            }
        }

        int res = 0;
        while(!stack.isEmpty()){
            res += stack.pop();
        }

        return res;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader input=new BufferedReader(new InputStreamReader(System.in));
        System.out.println(evaluateExpression(input.readLine()));
    }

}