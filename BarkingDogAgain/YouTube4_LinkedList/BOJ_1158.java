package BarkingDogAgain.YouTube4_LinkedList;

/**
 * 요세푸스 문제 [실버4]
 */
import java.io.*;
import java.util.*;
public class BOJ_1158 {
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		var n = Integer.parseInt(st.nextToken());
		var k = Integer.parseInt(st.nextToken());
		var q = new LinkedList<Integer>();
		for(int i = 1; i <= n; i++) {
			q.addLast(i);
		}
		var sb = new StringBuilder();
		sb.append("<");
		while(!q.isEmpty()) {
			for(int i = 0; i < k - 1; i++) {
				q.addLast(q.pollFirst());
			}
			sb.append(q.pollFirst());
			if(!q.isEmpty()) sb.append(", ");
		}
		sb.append(">");
		System.out.println(sb);
	}
}
