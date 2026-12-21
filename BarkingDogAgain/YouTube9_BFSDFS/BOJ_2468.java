package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 안전 영역 [실버1]
 */
import java.io.*;
import java.util.*;
public class BOJ_2468 {
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		int [][] map = new int [n][n];

		int max = 1;
		for(int i = 0; i < n; i++) {
			var st = new StringTokenizer(br.readLine());
			for(int j = 0; j < n; j++) {
				map[i][j] = Integer.parseInt(st.nextToken());
				max = Math.max(max, map[i][j]);
			}
		}
		int answer = 1;
		for(int i = 1; i <= max; i++) {
			answer = Math.max(answer, bfs(i, map, n));
		}

		System.out.println(answer);
	}
	public static int [] arx = {-1,1,0,0};
	public static int [] ary = {0,0,-1,1};
	public static int bfs(int height, int [][] map, int size) {
		int count = 0;
		boolean [][] visited = new boolean[size][size];
		for(int i = 0; i < size; i++) {
			for(int j = 0; j < size; j++) {
				if(map[i][j] <= height || visited[i][j]) continue;
				visited[i][j] = true;
				count++;
				Queue<int []> queue = new LinkedList<>();
				queue.add(new int[]{i, j});
				while(!queue.isEmpty()) {
					int [] cur = queue.poll();
					int x = cur[0];
					int y = cur[1];
					for(int k = 0; k < 4; k++) {
						int nx = x + arx[k];
						int ny = y + ary[k];
						if(0 > nx || 0 > ny || nx >= size || ny >= size) continue;
						if(visited[nx][ny] || map[nx][ny] <= height) continue;
						visited[nx][ny] = true;
						queue.add(new int[]{nx, ny});
					}
				}
			}
		}
		return count;
	}
}
