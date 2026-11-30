package BarkingDogAgain.YouTube4_LinkedList;

/**
 * 키로거 [실버2]
 */
import java.io.*;
import java.util.*;
public class BOJ_5397 {
	private static final ArrayDeque<Character> left = new ArrayDeque<>();
	private static final ArrayDeque<Character> right = new ArrayDeque<>();
	private static final char moveLeft = '<';
	private static final char moveRight = '>';
	private static final char backSpace = '-';
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		var sb = new StringBuilder();
		while (n-- > 0) {
			char[] words = br.readLine().toCharArray();
			for(int i = 0; i < words.length; i++) {
				switch (words[i]) {
					case moveLeft -> {
						if(left.isEmpty()) continue;
						right.addFirst(left.removeLast());
					}
					case moveRight -> {
						if(right.isEmpty()) continue;
						left.addLast(right.removeFirst());
					}
					case backSpace -> {
						if(left.isEmpty()) continue;
						left.removeLast();
					}
					default -> {
						left.addLast(words[i]);
					}
				}
			}
			for(char target : left) {
				sb.append(target);
			}
			for(char target : right) {
				sb.append(target);
			}
			sb.append("\n");
			left.clear();
			right.clear();
		}
		System.out.println(sb);
	}
}
/**
 *
 */
