package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 토마토 [골드5]
 */
import java.io.*;
import java.util.*;
public class BOJ_7576 {
	private static final int [] arx = {-1,1,0,0};
	private static final int [] ary = {0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int m = Integer.parseInt(st.nextToken());
		int n = Integer.parseInt(st.nextToken());
		int [][] map = new int[n][m];
		boolean [][] visited = new boolean[n][m];
		ArrayList<int[]> startPoints = new ArrayList<>();
		for(int i = 0; i < n; i++){
			st = new StringTokenizer(br.readLine());
			for(int j = 0; j < m; j++){
				map[i][j] = Integer.parseInt(st.nextToken());
				if(map[i][j] == 1) {
					startPoints.add(new int[] {i, j});
					visited[i][j] = true;
				}
			}
		}
		Queue<int[]> queue = new LinkedList<>(startPoints);
		while(!queue.isEmpty()){
			int [] cur = queue.poll();
			int x = cur[0];
			int y = cur[1];
			for(int i = 0; i < 4; i++) {
				int nx = x + arx[i];
				int ny = y + ary[i];
				if(0 > nx || 0 > ny || nx >= n || ny >= m) continue;
				if(map[nx][ny] == -1) continue;
				if(visited[nx][ny]) continue;
				map[nx][ny] =  map[x][y] + 1;
				visited[nx][ny] = true;
				queue.add(new int[] {nx, ny});
			}
		}
		// 토마토가 모두 익을 때까지의 최소 날짜
		int max = 0;
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < m; j++) {
				if(map[i][j] == 0) {
					System.out.println(-1);
					return;
				}
				max = Math.max(max, map[i][j]);
			}
		}
		System.out.println(max - 1);
	}
}
