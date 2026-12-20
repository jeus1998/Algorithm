package BarkingDogAgain.YouTube8_StackUses;

/**
 * 괄호의 값 [골드5]
 */
import java.io.*;
import java.util.*;
public class BOJ_2504 {
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		String data = br.readLine();
		char [] input = data.toCharArray();
		if(!isValid(input)) {
			System.out.println(0);
			return;
		}
		Stack<String> stack = new Stack<>();
		for(int i = 0; i < input.length; i++) {
			if(stack.isEmpty()) {
				stack.push(Character.toString(input[i]));
			}
			else if(stack.peek().equals("(") && input[i] == ')') {
				stack.pop();
				stack.push("2");
			}
			else if(stack.peek().equals("[") && input[i] == ']') {
				stack.pop();
				stack.push("3");
			}
			else if(input[i] == ')') {
				int temp = 0;
				while(!stack.peek().equals("(")) {
					temp += Integer.parseInt(stack.pop());
				}
				stack.pop();
				stack.push(Integer.toString(temp * 2));
			}
			else if(input[i] == ']') {
				int temp = 0;
				while(!stack.peek().equals("[")) {
					temp += Integer.parseInt(stack.pop());
				}
				stack.pop();
				stack.push(Integer.toString(temp * 3));
			}
			else stack.push(Character.toString(input[i]));
		}
		int answer = 0;
		while(!stack.isEmpty()) {
			answer += Integer.parseInt(stack.pop());
		}
		System.out.println(answer);
	}
	// 올바른 괄호인지 체크
	private static boolean isValid(char [] input) {
		Stack<Character> stack = new Stack<>();
		for(int i = 0; i < input.length; i++) {
			if(stack.isEmpty()) {
				stack.push(input[i]);
				continue;
			}
			if(stack.peek() == '(' && input[i] == ')') {
				stack.pop();
				continue;
			}
			if(stack.peek() == '[' && input[i] == ']') {
				stack.pop();
				continue;
			}
			stack.push(input[i]);
		}
		return stack.isEmpty();
	}
}