package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 벽 부수고 이동하기3 [골드1]
 */
import java.io.*;
import java.util.*;
public class BOJ_16933 {
	private static final int[] arx = {-1,1,0,0};
	private static final int[] ary = {0,0,-1,1};
	private static final int INF = 1000 * 1000 + 1;
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
		int l = Integer.parseInt(st.nextToken());
		int [][][] matrx = new int[l + 1][n][m];
		int [][] map = new int [n][m];
		for(int i = 0; i < n; i++){
			char[] inputs = br.readLine().toCharArray();
			for(int j = 0; j < m; j++){
				if(inputs[j] == '1') map[i][j] = -1;
				for(int k = 0; k <= l; k++){
					matrx[k][i][j] = INF;
				}
			}
		}
		matrx[0][0][0] = 1; // 홀수면 낮 짝수면 밤
		Queue<int[]> queue = new LinkedList<>();
		queue.add(new int[] {0,0,0});
		while (!queue.isEmpty()) {
			int [] cur = queue.poll();
			int z = cur[0];
			int x = cur[1];
			int y = cur[2];
			for(int i = 0; i < 4; i++){
				int nx = x + arx[i];
				int ny = y + ary[i];
				// ArrayOutOfIndex
				if(nx < 0 || ny < 0 || nx >= n || ny >= m) continue;
				// cant break wall
				if(map[nx][ny] == -1 && z == l) continue;
				int nz = z;
				if(map[nx][ny] == -1) nz++;
				int move = (matrx[z][x][y] % 2 == 0 && map[nx][ny] == -1) ? 2 : 1;
				if(matrx[nz][nx][ny] <= matrx[z][x][y] + move) continue;
				matrx[nz][nx][ny] = matrx[z][x][y] + move;
				queue.add(new int[] {nz,nx,ny});
			}
		}
		int min = INF;
		for(int i = 0; i <= l; i++) {
			min = Math.min(min, matrx[i][n-1][m-1]);
		}
		if(min == INF) System.out.println(-1);
		else System.out.println(min);
	}
}
/*
처음 이동할 때는 낮이고, 한 번 이동할 때마다 낮과 바이 바뀌게 된다.
벽은 l개 까지 부수고 이동하여도 된다.
낮에만 부술 수 있다.

[1, 2, 3, 4]
[2, 4, 4, 5]
[4, 5, 5, 6]
[5, 6, 6, 7]
[6, 8, 8, 8]
[7, 8, 9, 9]

[1000001, 1000001, 1000001, 1000001]
[1000001, 1000001, 1000001, 1000001]
[1000001, 1000001, 1000001, 1000001]
[1000001, 1000001, 1000001, 1000001]
[1000001, 1000001, 1000001, 1000001]
[1000001, 1000001, 1000001, 1000001]
9


 */