package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 영역 구하기 [실버1]
 */
import java.io.*;
import java.util.*;
public class BOJ_2583 {
	private static final int [] arx = {-1,1,0,0};
	private static final int [] ary = {0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
		int c = Integer.parseInt(st.nextToken()); // 직사각형의 개수
		int [][] map = new int[n][m];
		for(int i = 0; i < c; i++) {
			st = new StringTokenizer(br.readLine());
			int sy = Integer.parseInt(st.nextToken());
			int sx = Integer.parseInt(st.nextToken());
			int ey = Integer.parseInt(st.nextToken());
			int ex = Integer.parseInt(st.nextToken());
			for(int j = sx; j < ex; j++) {
				for(int k = sy; k < ey; k++) {
					map[j][k] = 1;
				}
			}
		}
		ArrayList<Integer> list = new ArrayList<>(); // 넓이를 담을 리스트
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < m; j++) {
				if(map[i][j] != 0) continue;
				map[i][j] = -1;
				int count = 1;
				Queue<int[]> queue = new LinkedList<>();
				queue.add(new int[] {i, j});
				while(!queue.isEmpty()) {
					int [] cur = queue.poll();
					for(int k = 0; k < 4; k++) {
						int nx = cur[0] + arx[k];
						int ny = cur[1] + ary[k];
						if(nx < 0 || ny < 0 || nx >= n || ny >= m) continue;
						if(map[nx][ny] != 0) continue;
						map[nx][ny] = -1;
						count++;
						queue.add(new int[] {nx, ny});
					}
				}
				list.add(count);
			}
		}
		Collections.sort(list);
		StringBuilder sb = new StringBuilder();
		sb.append(list.size()).append("\n");
		for (Integer integer : list) {
			sb.append(integer).append(" ");
		}
		System.out.println(sb);
	}
}
/*
[0, 0, 0, 0, 1, 1, 0]
[0, 1, 0, 0, 1, 1, 0]
[1, 1, 1, 1, 0, 0, 0]
[1, 1, 1, 1, 0, 0, 0]
[0, 1, 0, 0, 0, 0, 0]


 */