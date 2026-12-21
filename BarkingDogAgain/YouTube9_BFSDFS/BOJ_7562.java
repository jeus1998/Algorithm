package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 나이트의 이동 [실버1]
 */
import java.io.*;
import java.util.*;
public class BOJ_7562 {
	private static final int [] arx = {-1,-2,-2,-1,1,2,2,1};
	private static final int [] ary = {-2,-1,1,2,-2,-1,1,2};
	public static void main(String[] args) throws IOException {
		var br = new  BufferedReader(new InputStreamReader(System.in));
		int t = Integer.parseInt(br.readLine()); // 테스트케이스 개수
		StringBuilder sb = new StringBuilder();
		for(int i = 0; i < t; i++) {
			int n = Integer.parseInt(br.readLine()); // 체스판의 크기
			int [][] map = new int [n][n];
			var st = new StringTokenizer(br.readLine());
			int sx = Integer.parseInt(st.nextToken()); // 시작 좌표
			int sy = Integer.parseInt(st.nextToken());
			st = new StringTokenizer(br.readLine());
			int ex = Integer.parseInt(st.nextToken()); // 도착 좌표
			int ey = Integer.parseInt(st.nextToken());
			Queue<int[]> queue = new LinkedList<>();
			queue.add(new int[] {sx, sy});
			while(!queue.isEmpty()) {
				int [] cur = queue.poll();
				int x = cur[0];
				int y = cur[1];
				for(int j = 0; j < 8; j++) {
					int nx = x + arx[j];
					int ny = y + ary[j];
					if(0 > nx || 0 > ny || n <= nx || n <= ny) continue;
					if(nx == sx && ny == sy) continue;
					if(map[nx][ny] != 0) continue;
					map[nx][ny] = map[x][y] + 1;
					queue.add(new int[] {nx, ny});
				}
			}
			sb.append(map[ex][ey]).append("\n");
		}
		System.out.println(sb);
	}
}
