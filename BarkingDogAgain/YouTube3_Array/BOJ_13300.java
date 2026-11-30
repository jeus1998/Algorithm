package BarkingDogAgain.YouTube3_Array;

/**
 * 방배정 [브론즈2]
 */
import java.io.*;
import java.util.*;
public class BOJ_13300 {
	public static void main(String[] args) throws IOException {
		var br = new BufferedReader(new InputStreamReader(System.in));
		var st = new StringTokenizer(br.readLine());
		int N = Integer.parseInt(st.nextToken()); // 학생 수
		int K = Integer.parseInt(st.nextToken()); // 최대 인원 수 K
		int[][] students = new int[2][7]; // 학생 수 기록
		for(int i = 0; i < N; i++){
			st =  new StringTokenizer(br.readLine());
			int sex = Integer.parseInt(st.nextToken());
			int grade = Integer.parseInt(st.nextToken());
			students[sex][grade]++;
		}
		int answer = 0;
		for(int i = 0; i < 2; i++) {
			for(int j = 1; j <=6; j++) {
				answer += (int)Math.ceil(students[i][j]/(double)K);
			}
		}
		System.out.println(answer);
	}
}
/**
 * 방의 최소 개수
 * 남학생은 남학생끼리 여학생은 여학생끼리
 * 같은방에는 같은 학년의 학생들을 배정
 * input
 * - 성별(0: 여자/1: 남자), 학년(1~6)
 */
