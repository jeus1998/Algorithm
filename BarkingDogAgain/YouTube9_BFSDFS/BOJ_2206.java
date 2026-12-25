package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 벽 부수고 이동하기 [골드3]
 */
import java.io.*;
import java.util.*;
public class BOJ_2206 {
	private static final int[] arx = {-1,1,0,0};
	private static final int[] ary = {0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
		// 0: 이동 가능 1: 벽
		int [][] map = new int[n][m];
		for(int i = 0; i < n; i++){
			char[] inputs = br.readLine().toCharArray();
			for(int j = 0; j < m; j++){
				if(inputs[j] == '1') map[i][j] = 1;
			}
		}
		// z좌표 의미 -> 0: 벽 부심 1: 벽 안 부심
		int [][][] record = new int [2][n][m];
		for(int i = 0; i < 2; i++) {
			for(int j = 0; j < n; j++) {
				for(int k = 0; k < m; k++) {
					record[i][j][k] = Integer.MAX_VALUE / 2;
				}
			}
		}
		record[0][0][0] = 0;
		Queue<int[]> queue = new LinkedList<>();
		queue.add(new int[] {0, 0, 0});
		while(!queue.isEmpty()){
			int [] cur = queue.poll();
			int z = cur[0];
			int x = cur[1];
			int y = cur[2];
			for(int i = 0; i < 4; i++){
				int nx = x + arx[i];
				int ny = y + ary[i];
				int nz = z;
				// ArrayOutOfIndex
				if(0 > nx || 0 > ny || n <= nx || m <= ny) continue;
				// 이미 벽을 부셨는데 다음이 벽이라면
				if(z == 1 && map[nx][ny] == 1) continue;
				if(map[nx][ny] == 1 || z == 1) nz = 1;
				if(record[nz][nx][ny] <= record[z][x][y] + 1) continue;
				record[nz][nx][ny] = record[z][x][y] + 1;
				queue.add(new int[] {nz, nx, ny});
			}
		}
		// System.out.println(Arrays.deepToString(record));
		if(record[0][n-1][m-1] == Integer.MAX_VALUE / 2 && record[1][n-1][m-1] == Integer.MAX_VALUE / 2) {
			System.out.println(-1);
			return;
		}
		System.out.println(Math.min(record[0][n-1][m-1], record[1][n-1][m-1]) + 1);
	}
}
/*
[0, 1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823, 1073741823]

[1073741823, 1, 1073741823, 1073741823]
[1073741823, 1, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823, 1073741823]
[1073741823, 1073741823, 1073741823, 1073741823]
-1

 */