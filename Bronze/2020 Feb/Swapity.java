import java.util.*;
import java.io.*;

public class Swapity {
    public static void main(String[] args) throws IOException {
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("swap.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new  PrintWriter(new FileWriter("swap.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int A1 = Integer.parseInt(st.nextToken());
        int A2 = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int B1 = Integer.parseInt(st.nextToken());
        int B2 = Integer.parseInt(st.nextToken());
        br.close();
        A1--;A2--;B1--;B2--;
        int [] Arr = new int [N];
        for (int i=0;i<N;i++) {
            Arr[i] = i;
        }
        int [] Arr1 = Arr.clone();
        for (int i=A1;i<=A2;i++) {
            Arr[i] = Arr1[A2-i+A1];
        }
        Arr1 = Arr.clone();
        for (int i=B1;i<=B2;i++) {
            Arr[i] = Arr1[B2-i+B1];
        }
        ArrayList<Integer> Mapvals = new ArrayList<Integer>();
        for (int i=0;i<N;i++) {
            Mapvals.add(Arr[i]);
        }
        TreeMap<Integer, Integer> Map = new TreeMap<Integer, Integer>();
        for (int i=0;i<N;i++) {
            Map.put(i, Arr[i]);
            //System.out.println(i + " " + Mapvals.indexOf(i));
        }
        ArrayList<Integer> LastIndexes = new ArrayList<Integer>();
        int [][] Ans = new int [N][N];
        for (int i=0;i<N;i++) {
            Ans[i][0] = i;
            int counter = 0;
            //System.out.println(i + " " + counter);
            while (Map.get(Ans[i][counter])!=i) {
                counter++;
                Ans[i][counter] = Map.get(Ans[i][counter-1]);
                //System.out.println(Ans[i][counter] + " " + counter);
            }
            LastIndexes.add(counter+1);
        }
        for (int i=0;i<N;i++) {
            int reminder = K % LastIndexes.get(i);
            pw.println(Ans[i][reminder]+1);
        }
        pw.close();
    }
}