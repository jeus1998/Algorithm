package BarkingDogAgain.YouTube8_StackUses;

/**
 * 쇠막대기 [실버2]
 */
import java.io.*;
import java.util.*;
public class BOJ_10799 {
	private static final String LASER = "L";
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		char[] input = br.readLine().toCharArray();
		Stack<String> stack = new Stack<>();
		int answer = 0;
		for(char c : input) {
			if(stack.isEmpty()) {
				stack.push(Character.toString(c));
			}
			else if(stack.peek().equals("(") && c == ')') {
				stack.pop();
				stack.push(LASER);
			}
			else if(c == ')') {
				int laserCnt = 0;
				while(!stack.peek().equals("(")) {
					String target = stack.pop();
					if(target.equals(LASER)) laserCnt++;
					else laserCnt += Integer.parseInt(target);
				}
				stack.pop();
				answer += (laserCnt + 1);
				stack.push(Integer.toString(laserCnt));
			}
			else stack.push(Character.toString(c));
		}
		System.out.println(answer);
	}
}
