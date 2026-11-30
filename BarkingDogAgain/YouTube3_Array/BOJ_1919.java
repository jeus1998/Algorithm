package BarkingDogAgain.YouTube3_Array;

/**
 * 애너그램 만들기 [브론즈2]
 */
import java.io.*;
import java.util.*;
public class BOJ_1919 {
	public static void main(String[] args) throws IOException {
		var br =  new BufferedReader(new InputStreamReader(System.in));
		String str1 = br.readLine();
		String str2 = br.readLine();
		int[] str1Array = new int['z' - 'a' + 1];
		int[] str2Array = new int['z' - 'a' + 1];
		for(int i = 0; i < str1.length(); i++) {
			str1Array[str1.charAt(i) - 'a']++;
		}
		for(int i = 0; i < str2.length(); i++) {
			str2Array[str2.charAt(i) - 'a']++;
		}
		int answer = 0;
		for(int i = 0; i < str1Array.length; i++) {
			answer += Math.abs(str1Array[i] - str2Array[i]);
		}
		System.out.println(answer);
	}
}
