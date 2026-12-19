package BarkingDogAgain.YouTube8_StackUses;

/**
 * 괄호 [실버4]
 */
import java.io.*;
import java.util.*;
public class BOJ_9012 {
	private static final String NO = "NO";
	private static final String YES = "YES";
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		StringBuilder sb = new StringBuilder();
		Stack<Character> stack = new Stack<>();
		for (int i = 0; i < n; i++) {
			char [] inputs = br.readLine().toCharArray();
			for (int j = 0; j < inputs.length; j++) {
				if(!stack.isEmpty() && stack.peek() == '(' && inputs[j] == ')') {
					stack.pop();
					continue;
				}
				stack.push(inputs[j]);
			}
			if(stack.isEmpty()) sb.append(YES);
			else sb.append(NO);
			sb.append("\n");
			stack.clear();
		}
		System.out.println(sb);
	}
}
