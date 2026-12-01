package BarkingDogAgain.YouTube5_Stack;

import java.io.IOException;

/**
 * 탑 [골드5]
 */
import java.io.*;
import java.util.*;
public class BOJ_2493 {
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine()); // 탑의 개수
		var st = new StringTokenizer(br.readLine()); // 탑들의 높이
		int [] memo = new int[n];
		for(int i = 0; i < n; i++){
			memo[i] = Integer.parseInt(st.nextToken());
		}
		Stack<int[]> stack = new Stack<>();
		int [] answer = new int[n];
		for(int i = n - 1; i >= 0; i--) {
			int top = memo[i];
			if(stack.isEmpty()) {
				stack.push(new int[] {top, i});
				continue;
			}
			while(!stack.isEmpty() && stack.peek()[0] <= top) {
				int [] current = stack.pop();
				answer[current[1]] = i + 1;
			}
			stack.push(new int[] {top, i});
		}
		var sb = new StringBuilder();
		for(int i = 0; i < n; i++){
			sb.append(answer[i]).append(" ");
		}
		System.out.println(sb);
	}
}
/*
0 0 2 2 4
6 9 5 7 4
 */