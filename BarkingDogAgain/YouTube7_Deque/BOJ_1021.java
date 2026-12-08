package BarkingDogAgain.YouTube7_Deque;

/**
 * 회전하는 큐 [실버3]
 */
import java.io.*;
import java.util.*;
public class BOJ_1021 {
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		var n = Integer.parseInt(st.nextToken()); // 수의 개수
		var m = Integer.parseInt(st.nextToken()); // 뽑아내려는 수의 개수
		var deque = new LinkedList<Integer>();
		for(int i = 1; i <= n; i++) {
			deque.addLast(i);
		}
		st = new StringTokenizer(br.readLine());
		var queue = new LinkedList<Integer>();
		while(m-- > 0) {
			queue.addLast(Integer.parseInt(st.nextToken()));
		}
		var answer = 0;
		while(!queue.isEmpty()) {
			int cur = queue.pollFirst();
			int index = deque.indexOf(cur);
			int size = deque.size();
			if(index < size - index) {
				for(int i = 0; i < index; i++) {
					deque.addLast(deque.pollFirst());
				}
				answer += index;
				deque.pollFirst();
				continue;
			}
			answer += size - index;
			for(int i = 0; i < size - index; i++) {
				deque.addFirst(deque.pollLast());
			}
			deque.pollFirst();
		}
		System.out.println(answer);
	}
}