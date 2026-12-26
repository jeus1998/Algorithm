package BarkingDogAgain.YouTube9_BFSDFS;

/**
 * 확장 게임 [골드2]
 */
import java.io.*;
import java.util.*;
public class BOJ_16920 {
	private static final int INF = Integer.MAX_VALUE;
	private static final int[] arx = {-1,1,0,0};
	private static final int[] ary = {0,0,-1,1};
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken());
		int m = Integer.parseInt(st.nextToken());
		int p = Integer.parseInt(st.nextToken()); // 플레이어의 개수
		st = new StringTokenizer(br.readLine());
		int [] moves = new int[p + 1]; // 플레이어들이 움직일 수 있는 칸
		for(int i = 1; i <= p; i++) {
			moves[i] = Integer.parseInt(st.nextToken());
		}
		Queue<Queue<int[]>> queues = new LinkedList<>();
		for(int i = 0; i < p; i++) {
			queues.add(new LinkedList<>());
		}
		ArrayList<ArrayList<int[]>> lists = new ArrayList<>();
		for(int i = 0; i < p; i++) {
			lists.add(new ArrayList<>());
		}
		int [][] init = new int [n][m];
		int beforeArea = 0;
		int afterArea = 0;
		for(int i = 0; i < n; i++) {
			char[] inputs = br.readLine().toCharArray();
			for(int j = 0; j < m; j++){
				if(inputs[j] == '#') init[i][j] = -1;
				else if(inputs[j] != '.') {
					init[i][j] = inputs[j] - '0';
					lists.get(init[i][j] - 1).add(new int[]{i, j, 0});
				}
				else beforeArea++;
			}
		}
		for(int i = 0; i < p; i++) {
			Queue<int[]> queue = queues.poll();
			for(int j = 0; j < lists.get(i).size(); j++) {
				queue.add(lists.get(i).get(j));
			}
			queues.add(queue);
		}

		while (beforeArea != afterArea) {
			afterArea = beforeArea;
			for(int i = 1; i <= p; i++) {
				Queue<int[]> queue = queues.poll();
				Queue<int[]> nextQueue = new LinkedList<>();
				while (!queue.isEmpty()) {
					int [] cur = queue.poll();
					int x = cur[0];
					int y = cur[1];
					int move = cur[2];
					// 이미 이동을 끝남
					if(move == moves[i]) {
						nextQueue.add(new int[]{x, y, 0});
						continue;
					}
					move++;
					for(int j = 0; j < 4; j++) {
						int nx = x + arx[j];
						int ny = y + ary[j];
						// ArrayOutOfIndex
						if(nx < 0 || ny < 0 || nx >= n || ny >= m) continue;
						// 이미 성을 지음
						if(init[nx][ny] != 0) continue;
						init[nx][ny] = i;
						afterArea--;
						queue.add(new int[]{nx, ny, move});
					}
				}
				queues.add(nextQueue);
			}
			System.out.println(Arrays.deepToString(init));
			if(afterArea != beforeArea) {
				beforeArea = afterArea;
				afterArea = 0;
			}
			else break;
		}
		int [] answer = new int[p + 1];
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < m; j++) {
				if(init[i][j] == -1) continue;
				answer[init[i][j]]++;
			}
		}
		StringBuilder sb = new StringBuilder();
		for(int i = 1; i <= p; i++) {
			sb.append(answer[i]).append(" ");
		}
		System.out.println(sb);
	}
}
