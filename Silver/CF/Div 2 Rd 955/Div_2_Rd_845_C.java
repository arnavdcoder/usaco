import java.util.*;
import java.io.*;
import java.lang.Math;

public class Div_2_Rd_845_C {
    public static void main(String[] args) throws IOException {
		ArrayList<Integer> PNums = new ArrayList<Integer>();
        sieveOfEratosthenes(100000, PNums);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int N, M;
        int [] Arr;
        ArrayList<Integer> Powers = new ArrayList<Integer>();
        for (int u=0;u<T;u++) {
            st = new StringTokenizer(br.readLine());
            N = Integer.parseInt(st.nextToken());
            M = Integer.parseInt(st.nextToken());
            for (int i=0;i<PNums.size();i++) {
                Powers.add((int) (Math.log(M)/Math.log(PNums.get(i))));
            }
            Arr = new int[N];
            st = new StringTokenizer(br.readLine());
            
        }
    }
    public static void sieveOfEratosthenes(int n, ArrayList<Integer> PNums)
	{
		boolean prime[] = new boolean[n + 1];
		for (int i = 0; i <= n; i++)
			prime[i] = true;

		for (int p = 2; p * p <= n; p++) {
			if (prime[p] == true) {
				for (int i = p * p; i <= n; i += p)
					prime[i] = false;
			}
		}
		for (int i = 2; i <= n; i++) {
			if (prime[i] == true)
				PNums.add(i);
		}
	}
}

	