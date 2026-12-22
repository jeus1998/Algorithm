package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 토마토 [골드5]
 * 3차원 배열 선언 시 int[][][] map = new int[z][x][y];
 * 1차원 열
 * 2차원 행, 열
 * 3차원 높이, 행, 열
 */
import java.io.*;
import java.util.*;
public class BOJ_7569 {
	private static final int[] arx = {-1,1,0,0,0,0};
	private static final int[] ary = {0,0,-1,1,0,0};
	private static final int[] arz = {0,0,0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int m = Integer.parseInt(st.nextToken()); // y
		int n = Integer.parseInt(st.nextToken()); // x
		int l = Integer.parseInt(st.nextToken()); // z
		int[][][] map = new int[l][n][m];
		boolean[][][] visited = new boolean[l][n][m];
		Queue<int[]> queue = new LinkedList<>();
		int[][][] start = new int[l][n][m];
		for(int i = 0; i < l; i++){
			for(int j = 0; j < n; j++){
				st = new StringTokenizer(br.readLine());
				for(int k = 0; k < m; k++){
					map[i][j][k] = Integer.parseInt(st.nextToken());
					if(map[i][j][k] == 1) {
						queue.add(new int [] {i, j, k});
						map[i][j][k] = 0;
						visited[i][j][k] = true;
						start[i][j][k] = 1;
					}
					else if(map[i][j][k] == -1) visited[i][j][k] = true;
				}
			}
		}
		while(!queue.isEmpty()){
			int[] cur = queue.poll();
			for(int i = 0; i < 6; i++) {
				int nz = cur[0] + arx[i];
				int nx = cur[1] + ary[i];
				int ny = cur[2] + arz[i];
				if(0 > nx || 0 > ny || 0 > nz) continue;
				if(n <= nx || m <= ny || l <= nz) continue;
				if(visited[nz][nx][ny]) continue;
				visited[nz][nx][ny] = true;
				map[nz][nx][ny] = map[cur[0]][cur[1]][cur[2]] + 1;
				queue.add(new int [] {nz, nx, ny});
			}
		}
		int answer = 0;
		for(int i = 0; i < l; i++) {
			for(int j = 0; j < n; j++) {
				for(int k = 0; k < m; k++) {
					if(map[i][j][k] == -1) continue; // 벽
					if(map[i][j][k] == 0 && start[i][j][k] == 0) {
						System.out.println(-1);
						return;
					}
					answer = Math.max(answer, map[i][j][k]);
				}
			}
		}
		System.out.println(answer);
	}
}
/*
[0, 0], [0, 0], [0, 0], [0, 0], [0, 0]
[0, 0], [0, 0], [0, 1], [0, 0], [0, 0]
[0, 0], [0, 0], [0, 0], [0, 0], [0, 0]


 */