package BarkingDogAgain.YouTube5_Stack;

/**
 * 스택수열 [실버2]
 */
import java.io.*;
import java.util.*;
public class BOJ_1874 {
	public static void main(String[] args) throws IOException {
		var br = new  BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		Queue<Integer> q = new LinkedList<>();
		for(int i = 0; i < n; i++) {
			q.add(Integer.parseInt(br.readLine()));
		}
		Stack<Integer> st = new Stack<>();
		int cur = 1;
		int count = 0;
		var sb = new StringBuilder();
		for(int i = 0; i < n; i++) {
			int num = q.poll();
			while(cur < num + 1) {
				st.push(cur++);
				sb.append("+").append("\n");
				count++;
			}
			if(!st.isEmpty() && st.peek() == num) {
				st.pop();
				sb.append("-").append("\n");
				count++;
			}
		}
		if(count == n * 2) System.out.println(sb);
		else System.out.println("NO");
	}
}
