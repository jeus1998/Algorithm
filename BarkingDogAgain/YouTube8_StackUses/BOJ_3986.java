package BarkingDogAgain.YouTube8_StackUses;

import java.io.IOException;

/**
 * 좋은 단어 [실버4]
 */
import java.io.*;
import java.util.*;
public class BOJ_3986 {
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		int answer = 0;
		Stack<Character> stack = new Stack<>();
		for(int i = 0; i < n; i++) {
			char [] input = br.readLine().toCharArray();
			for(char c : input) {
				if(!stack.isEmpty() && stack.peek() == c) {
					stack.pop();
					continue;
				}
				stack.push(c);
			}
			if(stack.isEmpty()) answer++;
			stack.clear();
		}
		System.out.println(answer);
	}
}
