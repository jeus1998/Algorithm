package BarkingDogAgain.YouTube5_Stack;

/**
 * 스택 [실버4]
 */
import java.io.*;
import java.util.*;
public class BOJ_10828 {
	private static final Stack<Integer> stack = new Stack<>();
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		while (n-- > 0) {
			var st = new StringTokenizer(br.readLine());
			switch (st.nextToken()) {
				case "push" -> {
					int num = Integer.parseInt(st.nextToken());
					stack.push(num);
				}
				case "pop" -> {
					if(stack.empty()) System.out.println("-1");
					else System.out.println(stack.pop());
				}
				case "size" -> {
					System.out.println(stack.size());
				}
				case "empty" -> {
					if(stack.empty()) System.out.println("1");
					else System.out.println("0");
				}
				case "top" -> {
					if(stack.empty()) System.out.println("-1");
					else System.out.println(stack.peek());
				}
			}
		}
	}
}
/**
 * push X: 정수 X를 스택에 넣는 연산이다.
 * pop: 스택에서 가장 위에 있는 정수를 빼고, 그 수를 출력한다. 만약 스택에 들어있는 정수가 없는 경우에는 -1을 출력한다.
 * size: 스택에 들어있는 정수의 개수를 출력한다.
 * empty: 스택이 비어있으면 1, 아니면 0을 출력한다.
 * top: 스택의 가장 위에 있는 정수를 출력한다. 만약 스택에 들어있는 정수가 없는 경우에는 -1을 출력한다.
 */