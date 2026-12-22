package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 단지번호붙이기 [실버1]
 */
import java.io.*;
import java.util.*;
public class BOJ_2667 {
	private static final int[] arx = {-1,1,0,0};
	private static final int[] ary = {0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		int[][] map = new int[n][n];
		for(int i = 0; i < n; i++) {
			char [] input = br.readLine().toCharArray();
			for(int j = 0; j < n; j++) {
				map[i][j] = input[j] - '0';
			}
		}
		Queue<int[]> queue = new LinkedList<>();
		ArrayList<Integer> list = new ArrayList<>();
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < n; j++) {
				if(map[i][j] == -1 || map[i][j] == 0) continue;
				map[i][j] = -1;
				queue.add(new int[] {i, j});
				int count = 1;
				while(!queue.isEmpty()) {
					int[] cur = queue.poll();
					for(int k = 0; k < 4; k++) {
						int nx = cur[0] + arx[k];
						int ny = cur[1] + ary[k];
						if(nx < 0 || ny < 0 || nx >= n || ny >= n) continue;
						if(map[nx][ny] == -1 || map[nx][ny] == 0) continue;
						map[nx][ny] = -1;
						queue.add(new int[] {nx, ny});
						count++;
					}
				}
				list.add(count);
			}
		}
		StringBuilder sb = new StringBuilder();
		sb.append(list.size()).append("\n");
		Collections.sort(list);
		for(int i = 0; i < list.size(); i++) {
			sb.append(list.get(i)).append("\n");
		}
		System.out.println(sb);
	}
}
