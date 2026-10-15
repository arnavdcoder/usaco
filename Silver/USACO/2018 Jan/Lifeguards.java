import java.util.*;
import java.io.*;

public class Lifeguards {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("lifeguards.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("lifeguards.out"));
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int [] Indices = new int[2*N];
        int [][] Guards = new int [N][2];
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            Indices[2*i] = Integer.parseInt(st.nextToken());
            Guards[i][0] = Indices[2*i];
            Indices[2*i+1] = Integer.parseInt(st.nextToken());
            Guards[i][1] = Indices[2*i+1];
        }
        Arrays.sort(Indices);
        HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (int i=0;i<2*N;i++) {
            map.put(Indices[i], i);
        }
        for (int i=0;i<N;i++) {
            for (int j=0;j<2;j++) {
                Guards[i][j] = map.get(Guards[i][j]);
            }
        }
        int [] Arr = new int[Indices.length];
        for (int i=0;i<N;i++) {
            Arr[Guards[i][0]]++;
            Arr[Guards[i][1]]--;
        }
        int [] Prefix = new int[Arr.length];
        Prefix[0] = Arr[0];
        for (int i=1;i<Arr.length;i++) {
            Prefix[i] = Arr[i] + Prefix[i-1];
        }
        int [] Dist = new int[Arr.length-1];
        for (int i=1;i<Arr.length;i++) {
            Dist[i-1] = Indices[i] - Indices[i-1];
        }
        Arrays.sort(Guards, (a, b)->Integer.compare(a[0], b[0]));
        int [] LoneTime = new int[N];
        int index = 0;
        for (int i=0;i<N;i++) {
            for (int j=Math.max(index, Guards[i][0]);j<Guards[i][1];j=index) {
                index = j;
                if (Prefix[index]==1) LoneTime[i]+=Dist[index];
                index++;
                if (index>=2*N) {i=N;break;}
            }
        }
        int min = Integer.MAX_VALUE;
        for (int x : LoneTime) {
            min = Math.min(x, min); 
        }
        int ans = 0;
        for (int i=0;i<Dist.length;i++) {
            ans+=Dist[i];
        }
        //pw.println(Arrays.toString(Prefix));
        //pw.println(Arrays.toString(Dist));
        ans-=min;
        pw.println(ans);
        pw.close();
        br.close();
    }
}