package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 스타트링크 [실버1]
 */
import java.io.*;
import java.util.*;
public class BOJ_5014 {
	private static final String ERROR = "use the stairs";
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int f = Integer.parseInt(st.nextToken()); // 총 f층
		int s = Integer.parseInt(st.nextToken()); // 강호가 현재 있는 s층
		int g = Integer.parseInt(st.nextToken()); // 스타트링크 위치 g층
		int u = Integer.parseInt(st.nextToken()); // +u
		int d = Integer.parseInt(st.nextToken()); // -d
		int [] move = {u, -d};
		int [] map = new int [f + 1];
		Arrays.fill(map, -1);
		map[s] = 0;
		Queue<Integer> queue = new LinkedList<>();
		queue.add(s);
		while(!queue.isEmpty()){
			int cur = queue.poll();
			for(int i = 0; i < 2; i++) {
				int nx = cur + move[i];
				if(nx <= 0 || nx > f) continue;
				if(map[nx] != -1) continue;
				map[nx] = map[cur] + 1;
				queue.add(nx);
			}
		}
		if(map[g] == -1) System.out.println(ERROR);
		else System.out.println(map[g]);
	}
}
