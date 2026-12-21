package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 그림 [실버1]
 */
import java.io.*;
import java.util.*;
public class BOJ_1926 {
	private static int [] arx = {-1,1,0,0};
	private static int [] ary = {0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
		int [][] map = new int [n][m];
		for(int i=0; i<n; i++){
			st = new StringTokenizer(br.readLine());
			for(int j=0; j<m; j++){
				map[i][j] =Integer.parseInt(st.nextToken());
			}
		}
		int count = 0; // 그림의 개수
		int max = 0;   // 가장 넓은 그림의 넓이
		Queue<int[]> queue = new LinkedList<>();
		for(int i=0; i<n; i++) {
			for(int j=0; j<m; j++) {
				if(map[i][j] != 1) continue; // 방문한곳, 그림이 아닌 부위 continue
				count++;
				int tempSize = 1;
				map[i][j] = -1;
				queue.add(new int[] {i , j});
				while(!queue.isEmpty()){
					int [] cur = queue.poll();
					int x = cur[0];
					int y = cur[1];
					for(int k=0; k<4; k++){
						int nx = x + arx[k];
						int ny = y + ary[k];
						if(0 <= nx && 0 <= ny && nx < n && ny < m && map[nx][ny] == 1) {
							map[nx][ny] = -1;
							tempSize++;
							queue.add(new int[] {nx, ny});
						}
					}
				}
				max = Math.max(max, tempSize);
			}
		}
		System.out.println(count);
		System.out.println(max);
	}
}
