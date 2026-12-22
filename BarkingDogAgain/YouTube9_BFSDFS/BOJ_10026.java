package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 적록색약 [골드5]
 */
import java.io.*;
import java.util.*;
public class BOJ_10026 {
	private final static int [] arx = {-1,1,0,0};
	private final static int [] ary = {0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		char [][] board = new char[n][n];
		for(int i = 0; i < n; i++){
			char [] input = br.readLine().toCharArray();
			for(int j = 0; j < n; j++){
				board[i][j] = input[j];
			}
		}
		Queue<int[]> queue = new LinkedList<>();
		boolean[][] visited = new boolean[n][n];
		int no = bfs(queue, visited, board, n);  // 적록색약이 아닌 사람이 봤을 때
		// 방문값 초기화
		for(int i = 0; i < n; i++){
			Arrays.fill(visited[i], false);
		}
		// 적록색약인 사람이 봤을 때 기준으로 바꾸기위해 'G' -> 'R' 통일
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < n; j++) {
				if(board[i][j] == 'G') board[i][j] = 'R';
			}
		}
		int yes = bfs(queue, visited, board, n); //  적록색약인 사람이 봤을 때
		System.out.println(no + " " + yes);
	}
	private static int bfs(Queue<int[]> queue, boolean[][] visited, char[][] board, int n) {
		int answer = 0;
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < n; j++) {
				if(visited[i][j]) continue;
				answer++;
				queue.add(new int[] {i, j});
				visited[i][j] = true;
				while(!queue.isEmpty()){
					int [] cur = queue.poll();
					for(int k = 0; k < 4; k++){
						int nx = cur[0] + arx[k];
						int ny = cur[1] + ary[k];
						if(0 > nx || 0 > ny || nx >= n || ny >= n) continue;
						if(visited[nx][ny] || board[nx][ny] != board[i][j]) continue;
						visited[nx][ny] = true;
						queue.add(new int[] {nx, ny});
					}
				}
			}
		}
		return answer;
	}
}
