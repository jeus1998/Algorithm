package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 유기농 배추 [실버2]
 */
import java.io.*;
import java.util.*;
public class BOJ_1012 {
	private static final int [] arx = {-1,1,0,0};
	private static final int [] ary = {0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int t = Integer.parseInt(br.readLine()); // 테스트케이스 개수
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < t; i++) {
			var st = new StringTokenizer(br.readLine());
			int n = Integer.parseInt(st.nextToken());
			int m = Integer.parseInt(st.nextToken());
			int k = Integer.parseInt(st.nextToken());
			int [][] map = new int[n][m];
			// 배추 위치 기록
			for(int j = 0; j < k; j++) {
				st = new StringTokenizer(br.readLine());
				int x = Integer.parseInt(st.nextToken());
				int y = Integer.parseInt(st.nextToken());
				map[x][y] = 1;
			}
			int count = 0;
			Queue<int[]> q = new LinkedList<>();
			for(int a = 0; a < n; a++) {
				for(int b = 0; b < m; b++) {
					if(map[a][b] == 0 || map[a][b] == -1) continue;
					count++;
					q.add(new int[] {a, b});
					while(!q.isEmpty()) {
						int [] cur =  q.poll();
						int x = cur[0];
						int y = cur[1];
						for(int c = 0; c < 4; c++) {
							int nx = arx[c] + x;
							int ny = ary[c] + y;
							if(0 > nx || 0 > ny || n <= nx || m <= ny) continue;
							if(map[nx][ny] == 0 || map[nx][ny] == -1) continue;
							map[nx][ny] = -1;
							q.add(new int[] {nx, ny});
						}
					}
				}
			}
			sb.append(count).append("\n");
		}
		System.out.println(sb);
	}
}
