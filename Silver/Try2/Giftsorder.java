import java.util.*;
import java.io.*;

public class Giftsorder {
    static class Tree {
        int [] ansm, ansp, minm, minp, maxm, maxp;
        public Tree(int [] arr) {
            ansm = new int[arr.length*2];
            ansp = new int[arr.length*2];
            minm = new int[arr.length*2];
            minp = new int[arr.length*2];
            maxm = new int[arr.length*2];
            maxp = new int[arr.length*2];
            for (int i=arr.length;i<ansm.length;i++) {
                minm[i] = maxm[i] = arr[i-arr.length]-(i-arr.length);
                minp[i] = maxp[i] = arr[i-arr.length]+(i-arr.length);
                if (arr[i-arr.length]==-1) {
                    minm[i] = minp[i] = Integer.MAX_VALUE/2;
                    maxm[i] = maxp[i] = Integer.MIN_VALUE/2;
                } 
            }
            for (int i=arr.length-1;i>0;i--) {
                minm[i] = Math.min(minm[2*i], minm[2*i+1]);
                maxm[i] = Math.max(maxm[2*i], maxm[2*i+1]);
                minp[i] = Math.min(minp[2*i], minp[2*i+1]);
                maxp[i] = Math.max(maxp[2*i], maxp[2*i+1]);
                ansm[i] = Math.max(Math.max(ansm[2*i], ansm[2*i+1]), maxm[2*i+1]-minm[2*i]);
                ansp[i] = Math.max(Math.max(ansp[2*i], ansp[2*i+1]), maxp[2*i]-minp[2*i+1]);
            }
        }
        public void update(int i, int val) {
            i+=ansm.length/2;
            minm[i] = maxm[i] = val-(i-ansm.length/2);
            minp[i] = maxp[i] = val+(i-ansm.length/2);
            i/=2;
            while (i>0) {
                minm[i] = Math.min(minm[2*i], minm[2*i+1]);
                maxm[i] = Math.max(maxm[2*i], maxm[2*i+1]);
                minp[i] = Math.min(minp[2*i], minp[2*i+1]);
                maxp[i] = Math.max(maxp[2*i], maxp[2*i+1]);
                ansm[i] = Math.max(Math.max(ansm[2*i], ansm[2*i+1]), maxm[2*i+1]-minm[2*i]);
                ansp[i] = Math.max(Math.max(ansp[2*i], ansp[2*i+1]), maxp[2*i]-minp[2*i+1]);
                i/=2;
            }
        }
        public int ans() {
            return Math.max(ansm[1], ansp[1]);
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int Q = Integer.parseInt(st.nextToken());
            int size = 1;
            while (size<N) size<<=1;
            int [] arr = new int[size];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) arr[i] = Integer.parseInt(st.nextToken());
            for (int i=N;i<size;i++) arr[i] = -1;
            Tree segtree = new Tree(arr);
            for (int i=0;i<Q;i++) {
                pw.println(segtree.ans());
                st = new StringTokenizer(br.readLine());
                int ind = Integer.parseInt(st.nextToken())-1;
                int val = Integer.parseInt(st.nextToken());
                segtree.update(ind, val);
            }
            pw.println(segtree.ans());
        }
        pw.close();
        br.close();
    }
}