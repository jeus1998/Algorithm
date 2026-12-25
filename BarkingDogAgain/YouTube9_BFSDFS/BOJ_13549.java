package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 숨바꼭질3 [골드4]
 */
import java.io.*;
import java.util.*;
public class BOJ_13549 {
	private static final int INF = 200001;
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken()); // n 수빈 위치
		int k = Integer.parseInt(st.nextToken()); // k 동생 위치
		int[] map = new int[INF];
		Arrays.fill(map, INF);
		map[n] = 0;
		Queue<Integer> q = new LinkedList<>();
		q.add(n);
		while (!q.isEmpty()) {
			int cur = q.poll();
			for(int i = 0; i < 3; i++) {
				int nx = 0;
				int move = 0;
				if(i == 0) {
					nx = cur + 1;
					move = 1;
				}
				if(i == 1) {
					nx = cur - 1;
					move = 1;
				}
				if(i == 2) nx = cur * 2;
				// ArrayOutOfIndex
				if(nx < 0 || nx >= INF) continue;
				if(map[nx] <= map[cur] + move) continue;
				map[nx] = map[cur] + move;
				q.add(nx);
			}
		}
		System.out.println(map[k]);
	}
}
