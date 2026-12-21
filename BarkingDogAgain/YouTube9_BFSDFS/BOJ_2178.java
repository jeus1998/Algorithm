package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 미로 탐색 [실버1]
 */
import java.io.*;
import java.util.*;
public class BOJ_2178 {
	private static final int [] arx = {-1,1,0,0};
	private static final int [] ary = {0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
		boolean[][] visited = new boolean[n][m];
		int [][] map = new int[n][m];
		for(int i = 0; i < n; i++) {
			char[] line = br.readLine().toCharArray();
			for(int j = 0; j < m; j++) {
				map[i][j] = Integer.parseInt(Character.toString(line[j]));
			}
		}
		Queue<int[]> queue = new LinkedList<>();
		queue.add(new int[] {0, 0});
		visited[0][0] = true;
		while(!queue.isEmpty()) {
			int [] cur = queue.poll();
			int x = cur[0];
			int y = cur[1];
			for(int i = 0; i < 4; i++) {
				int nx = x + arx[i];
				int ny = y + ary[i];
				if(0 > nx || 0 > ny || n <= nx || m <= ny) continue;
				if(visited[nx][ny] || map[nx][ny] == 0) continue;
				visited[nx][ny] = true;
				map[nx][ny] = map[x][y] + 1;
				queue.add(new int[] {nx, ny});
			}
		}
		System.out.println(map[n - 1][m - 1]);
	}
}
