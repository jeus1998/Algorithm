package BarkingDogAgain.YouTube7_Deque;

/**
 * AC [골드5]
 */
import java.io.*;
import java.util.*;
public class BOJ_5430 {
	private static boolean flag = true;
	private static boolean front = true;
	private static final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	public static void main(String[] args) throws IOException {
		int t = Integer.parseInt(br.readLine()); // 테스트 케이스 개수
		StringBuilder sb = new StringBuilder();
		for(int i=0; i<t; i++) {
			flag = true;
			front = true;
			char [] commands = br.readLine().toCharArray(); // 명령어
			int n = Integer.parseInt(br.readLine()); // 배열에 들어있는 숫자 n
			ArrayDeque<Integer> deque = makeDeque(n, br.readLine()); // 숫자 배열로 변환
			ArrayDeque<Integer> answer = playDeque(commands, deque); // 함수 실행
			if(!flag) {
				sb.append("error").append("\n");
				continue;
			}
			sb.append("[");
			while(!deque.isEmpty()) {
				if(front)sb.append(deque.pollFirst());
				else sb.append(deque.pollLast());
				if(!deque.isEmpty()) sb.append(",");
			}
			sb.append("]").append("\n");
		}
		System.out.println(sb);
	}
	private static ArrayDeque<Integer> playDeque(char[] commands, ArrayDeque<Integer> deque) {
		for(char command : commands) {
			if(command == 'R') {
				front = !front;
				continue;
			}
			if(deque.isEmpty()) {
				flag = false;
				return deque;
			}
			if(front) {
				deque.pollFirst();
				continue;
			}
			deque.pollLast();
		}
		return deque;
	}

	private static ArrayDeque<Integer> makeDeque(int n, String input) {
		ArrayDeque<Integer> deque = new ArrayDeque<>();
		if(n==0) return deque;
		input = input.replace("[", "")
			.replace("]", "");
		String [] convert = input.split(",");
		for(int i=0; i<n; i++) {
			deque.add(Integer.parseInt(convert[i]));
		}
		return deque;
	}
}
