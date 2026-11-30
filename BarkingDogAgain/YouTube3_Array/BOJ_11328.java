package BarkingDogAgain.YouTube3_Array;

/**
 * Strfry [브론즈2]
 */
import java.io.*;
import java.util.*;
public class BOJ_11328 {
	private static final String POSSIBLE = "Possible";
	private static final String IMPOSSIBLE = "Impossible";
	private static final String NEXT = "\n";
	public static void main(String[] args) throws IOException {
		var br =  new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		var sb = new StringBuilder();
		while (n-- > 0) {
			var st = new StringTokenizer(br.readLine());
			String str1 = st.nextToken();
			String str2 = st.nextToken();
			if(str1.length() != str2.length()) {
				sb.append(IMPOSSIBLE).append(NEXT);
				continue;
			}
			int [] strCount1 = new int ['z' - 'a' + 1];
			int [] strCount2 = new int ['z' - 'a' + 1];
			for (int i = 0; i < str1.length(); i++) {
				strCount1[str1.charAt(i) - 'a']++;
				strCount2[str2.charAt(i) - 'a']++;
			}
			boolean flag = true;
			for(int i = 0; i < strCount1.length; i++) {
				if(strCount1[i] != strCount2[i]) {
					flag = false;
					break;
				}
			}
			if(flag) sb.append(POSSIBLE);
			else sb.append(IMPOSSIBLE);
			sb.append(NEXT);
		}
		System.out.println(sb);
	}
}
