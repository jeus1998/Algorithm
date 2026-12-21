package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 숨바꼭질 [실버1]
 */
import java.io.*;
import java.util.*;
public class BOJ_1697 {
	private static int [] arx = {-1,1,2};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken()); // 수빈이의 위치
		int k = Integer.parseInt(st.nextToken()); // 동생의 위치
		int [] map = new int [200001];
		Arrays.fill(map, -1);
		map[n] = 0;
		Queue<Integer> queue = new LinkedList<>();
		queue.add(n);
		while(!queue.isEmpty()) {
			int cur =  queue.poll();
			for(int i = 0; i < 3; i++) {
				int nx = i != 2 ? cur + arx[i] : cur * arx[i];
				if(nx < 0 || nx > 200000) continue;
				if(map[nx] != -1) continue;
				map[nx] = map[cur] + 1;
				queue.add(nx);
			}
		}
		System.out.println(map[k]);
	}
}
