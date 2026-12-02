package BarkingDogAgain.YouTube5_Stack;

/**
 * 옥상 정원 꾸미기 [골드5]
 */
import java.io.*;
import java.util.*;
public class BOJ_6198 {
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine()); // 빌딩의 개수
		int [] buildings = new int[n];
		for (int i = 0; i < n; i++) {
			buildings[i] = Integer.parseInt(br.readLine());
		}
		Stack<int[]> stack = new Stack<>();
		long answer = 0;
		for(int i = 0; i < n; i++){
			int height = buildings[i];
			if(stack.empty()) {
				stack.push(new int []{height, i});
				continue;
			}
			while(!stack.isEmpty() && stack.peek()[0] <= height) {
				answer += i - stack.pop()[1] - 1;
			}
			stack.push(new int []{height, i});
		}
		while(!stack.empty()){
			answer += n - stack.pop()[1] - 1;
		}
		System.out.println(answer);
	}
}
