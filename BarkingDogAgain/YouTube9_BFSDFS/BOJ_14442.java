package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 벽 부수고 이동하기 2 [골드3]
 */
import java.io.*;
import java.util.*;
public class BOJ_14442 {
	private static final int INF = 1000000;
	private static final int [] arx = {-1,1,0,0};
	private static final int [] ary = {0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken()); // 행
		int m = Integer.parseInt(st.nextToken()); // 열
		int l = Integer.parseInt(st.nextToken()); // break wall cnt
		int [][] matrix = new int[n][m];
		int [][][] map = new int[l + 1][n][m];
		for(int i = 0; i < n; i++){
			char[] inputs = br.readLine().toCharArray();
			for(int j = 0; j < m; j++){
				if(inputs[j] == '1') matrix[i][j] = -1;
				else matrix[i][j] = INF;
				for(int k = 0; k <= l; k++) {
					map[k][i][j] = INF;
				}
			}
		}
		map[0][0][0] = 1;
		Queue<int[]> queue = new LinkedList<>();
		queue.add(new int[] {0, 0, 0});
		while(!queue.isEmpty()){
			int[] cur = queue.poll();
			int z = cur[0];
			int x = cur[1];
			int y = cur[2];
			for(int i = 0; i < 4; i++){
				int nx = x + arx[i];
				int ny = y + ary[i];
				// ArrayOutOfIndex
				if(nx < 0 || ny < 0 || nx >= n || ny >= m) continue;
				// 더이상 벽 부시기 x
				if(z == l && matrix[nx][ny] == -1) continue;
				int nz = matrix[nx][ny] == -1 ? z + 1 : z;
				if(map[nz][nx][ny] <= map[z][x][y] + 1) continue;
				map[nz][nx][ny] = map[z][x][y] + 1;
				queue.add(new int[] {nz, nx, ny});
			}
		}
		int min = INF;
		for(int i = 0; i <= l; i++){
			min = Math.min(min, map[i][n-1][m-1]);
		}
		if(min == INF) System.out.println(-1);
		else System.out.println(min);
	}
}
