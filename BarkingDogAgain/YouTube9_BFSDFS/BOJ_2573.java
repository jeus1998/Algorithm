package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 빙산 [골드4]
 */
import java.io.*;
import java.util.*;
public class BOJ_2573 {
	private static boolean stop = false;
	private static int year = 0;
	private static int [][] map;
	private static int n, m;
	private static int[] arx = {-1,1,0,0};
	private static int[] ary = {0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		n = Integer.parseInt(st.nextToken());
		m = Integer.parseInt(st.nextToken());
		map = new int[n][m];
		// 초기 빙산의 정보
		for(int i = 0; i < n; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j = 0; j < m; j++) {
				map[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		while(true) {
			step1();
			if(step2() >= 2) break;
			if(stop) break;
		}

		if(stop) System.out.println(0);
		else System.out.println(year);
	}
	// 빙산 녹이기
	private static void step1() {
		year++;
		Queue<int[]> queue = new LinkedList<>();
		boolean[][] visited = new boolean[n][m];
		int [][] original = new int [n][m];
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < m; j++) {
				original[i][j] = map[i][j];
			}
		}
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < m; j++) {
				if(map[i][j] == 0 || visited[i][j]) continue;
				visited[i][j] = true;
				queue.add(new int[] {i, j});
				while(!queue.isEmpty()) {
					int[] cur = queue.poll();
					int x = cur[0];
					int y = cur[1];
					for(int k = 0; k < 4; k++) {
						int nx = x + arx[k];
						int ny = y + ary[k];
						if(!valid(nx, ny) || visited[nx][ny]) continue;
						if(original[nx][ny] == 0 && map[x][y] > 0) {
							map[x][y]--;
							continue;
						}
						if(map[nx][ny] > 0) {
							queue.add(new int[] {nx, ny});
							visited[nx][ny] = true;
						}
					}
				}
				break;
			}
		}
	}
	private static int step2() {
		int count = 0;
		int zeroCnt = 0;
		boolean[][] visited = new boolean[n][m];
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < m; j++) {
				if(map[i][j] == 0) {
					zeroCnt++;
					continue;
				}
				if(visited[i][j]) continue;
				count++;
				visited[i][j] = true;
				Queue<int[]> queue = new LinkedList<>();
				queue.add(new int[] {i, j});
				while(!queue.isEmpty()) {
					int[] cur = queue.poll();
					int x = cur[0];
					int y = cur[1];
					for(int k = 0; k < 4; k++) {
						int nx = x + arx[k];
						int ny = y + ary[k];
						if(!valid(nx, ny) || visited[nx][ny] || map[nx][ny] == 0) continue;
						visited[nx][ny] = true;
						queue.add(new int[] {nx, ny});
					}
				}
			}
		}
		if(zeroCnt == n * m) {
			stop = true;
			return count;
		}
		return count;
	}
	private static boolean valid(int nx, int ny) {
		if(0 > nx || 0 > ny || n <= nx || m <= ny) return false;
		return true;
	}
}