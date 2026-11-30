package BarkingDogAgain.YouTube4_LinkedList;

/**
 * 에디터 [실버2]
 */
import java.io.*;
import java.util.*;
public class BOJ_1406 {
	private static final Deque<Character> left = new LinkedList<>();
	private static final Deque<Character> right = new LinkedList<>();
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		String input = br.readLine();
		int count = Integer.parseInt(br.readLine());
		for(int i = 0; i < input.length(); i++) {
			left.add(input.charAt(i));
		}
		while (count -- > 0) {
			var st = new StringTokenizer(br.readLine());
			var command = st.nextToken();
			if(command.equals("L")) {
				if(left.isEmpty()) continue;
				right.addFirst(left.removeLast());
				continue;
			}
			if(command.equals("D")) {
				if(right.isEmpty()) continue;
				left.addLast(right.removeFirst());
				continue;
			}
			if(command.equals("B")) {
				if(left.isEmpty()) continue;
				left.removeLast();
				continue;
			}
			char extra = st.nextToken().charAt(0);
			left.addLast(extra);
		}
		var sb = new StringBuilder();
		while(!left.isEmpty()) {
			sb.append(left.removeFirst());
		}
		while(!right.isEmpty()) {
			sb.append(right.removeFirst());
		}
		System.out.println(sb);
	}
}
