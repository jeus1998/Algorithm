package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 상범 빌딩 [골드5]
 */
import java.io.*;
import java.util.*;
public class BOJ_6593 {
	private final static int [] arx = {0,0,-1,1,0,0};
	private final static int [] ary = {-1,1,0,0,0,0};
	private final static int [] arz = {0,0,0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var sb = new StringBuilder();
		while(true) {
			var st = new StringTokenizer(br.readLine());
			int l = Integer.parseInt(st.nextToken()); // z
			int r = Integer.parseInt(st.nextToken()); // x
			int c = Integer.parseInt(st.nextToken()); // y
			if(l == 0 && r == 0 && c == 0) break;
			int[][][] map = new int[l][r][c];
			int sz = 0, sx = 0, sy = 0;
			int ez = 0, ex = 0, ey = 0;
			for(int i = 0; i < l; i++) {
				for(int j = 0; j < r; j++) {
					char[] input = br.readLine().toCharArray();
					for(int k = 0; k < c; k++) {
						if(input[k] == 'S') {
							sz = i; sx = j; sy = k;
							continue;
						}
						if(input[k] == 'E') {
							ez = i; ex = j; ey = k;
						}
						if(input[k] == '#') {
							map[i][j][k] = -1;
							continue;
						}
						map[i][j][k] = Integer.MAX_VALUE / 2;
					}
				}
				br.readLine();
			}
			Queue<int[]> queue = new LinkedList<>();
			queue.add(new int[]{sz, sx, sy});
			map[sz][sx][sy] = 0;
			while(!queue.isEmpty()) {
				int [] cur = queue.poll();
				for(int i = 0; i < 6; i++) {
					int nz = cur[0] + arx[i];
					int nx = cur[1] + ary[i];
					int ny = cur[2] + arz[i];
					if(nx < 0 || ny < 0 || nz < 0 || nz >= l || nx >= r || ny >= c) continue;
					if(map[nz][nx][ny] == -1) continue;
					if(map[nz][nx][ny] <= map[cur[0]][cur[1]][cur[2]] + 1) continue;
					map[nz][nx][ny] = map[cur[0]][cur[1]][cur[2]] + 1;
					queue.add(new int[]{nz, nx, ny});
				}
			}
			if(map[ez][ex][ey] == Integer.MAX_VALUE / 2) sb.append("Trapped!");
			else sb.append("Escaped in ").append(map[ez][ex][ey]).append(" minute(s).");
			sb.append("\n");
		}
		System.out.println(sb);
	}
}
