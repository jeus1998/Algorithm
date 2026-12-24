package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 불! [골드3]
 */
import java.io.*;
import java.util.*;
public class BOJ_4179 {
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken()); // 행
		int m = Integer.parseInt(st.nextToken()); // 열
		int[][] fire = new int[n][m]; // 불이 이동
		int[][] move = new int[n][m]; // 지훈이가 이동

		ArrayList<int[]> jihun =  new ArrayList<>();
		ArrayList<int[]> fireStart = new ArrayList<>();

		// 초기 데이터 삽입
		for(int i = 0; i < n; i++) {
			char[] inputs = br.readLine().toCharArray();
			for(int j = 0; j < m; j++) {
				switch(inputs[j]) {
					case '#' -> {
						fire[i][j] = -1;
						move[i][j] = -1;
					}
					case 'J' -> {
						jihun.add(new int[] {i, j});
						fire[i][j] = n * m;
					}
					case 'F' -> {
						fireStart.add(new int[] {i, j});
						move[i][j] = n * m;
					}
					default -> {
						fire[i][j] = n * m;
						move[i][j] = n * m;
					}
				}
			}
		}
		bfs(jihun, move, n, m);
		bfs(fireStart, fire, n, m);
		int answer = Integer.MAX_VALUE;
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < m; j++) {
				if(move[i][j] == -1 || move[i][j] == n * m) continue;
				if(move[i][j] >= fire[i][j]) continue;
				if(i == 0 || j == 0 || i == n - 1 || j == m - 1) {
					answer = Math.min(answer, move[i][j]);
				}
			}
		}
		if(answer == Integer.MAX_VALUE)
			System.out.println("IMPOSSIBLE");
		else System.out.println(answer + 1);
	}
	private static final int [] arx = {0,0,-1,1};
	private static final int [] ary = {-1,1,0,0};

	private static void bfs(ArrayList<int[]> startPoints, int[][] board, int n, int m) {
		Queue<int[]> q = new LinkedList<>(startPoints);
		while (!q.isEmpty()) {
			int[] cur = q.poll();
			for(int i = 0; i < 4; i++) {
				int nx = cur[0] + arx[i];
				int ny = cur[1] + ary[i];
				if(nx < 0 || ny < 0 || nx >= n || ny >= m) continue;
				if(board[nx][ny] == -1) continue;
				if(board[nx][ny] <= board[cur[0]][cur[1]] + 1) continue;
				board[nx][ny] = board[cur[0]][cur[1]] + 1;
				q.add(new int[] {nx, ny});
			}
		}
	}
}
