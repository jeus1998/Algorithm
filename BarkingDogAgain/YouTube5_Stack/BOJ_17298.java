package BarkingDogAgain.YouTube5_Stack;

/**
 * 오큰수 [골드4]
 */
import java.io.*;
import java.util.*;
public class BOJ_17298 {
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine()); // 숫자의 개수
		var st = new StringTokenizer(br.readLine());
		int [] answer = new int[n];
		Arrays.fill(answer, -1);
		Stack<int[]> stack = new Stack<>();
		for(int i = 0; i < n; i++) {
			int cur = Integer.parseInt(st.nextToken());
			if(i == 0) {
				stack.push(new int[] {i, cur});
				continue;
			}
			while(!stack.isEmpty() && stack.peek()[1] < cur) {
				 answer[stack.pop()[0]]= cur;
			}
			stack.push(new int[] {i, cur});
		}
		var sb = new StringBuilder();
		for(int i = 0; i < n; i++) {
			sb.append(answer[i]).append(" ");
		}
		System.out.println(sb);
	}
}
