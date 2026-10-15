import java.util.*;
import java.io.*;

public class Compatiblepairs {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        long A = Integer.parseInt(st.nextToken());
        long B = Integer.parseInt(st.nextToken());
        Id [] arr = new Id[N];
        for (int i=0;i<N;i++) {
            st = new StringTokenizer(br.readLine());
            arr[i] = new Id(st.nextToken(), st.nextToken());
        }
        Arrays.sort(arr);
        int left = 0;
        int right = N-1;
        while (left<=right) {
            if (arr[left].val+arr[right].val==A) {
                arr[left].aind = right;
                arr[right--].aind = left++;
            }
            else if (arr[left].val+arr[right].val>A) {
                right--;
            }
            else /*if (arr[left].val+arr[right].val<A)*/ {
                left++;
            }
        }
        left = 0;
        right = N-1;
        while (left<=right) {
            if (arr[left].val+arr[right].val==B) {
                arr[left].bind = right--;
                arr[right].bind = left++;
            }
            else if (arr[left].val+arr[right].val>B) {
                right--;
            }
            else /*if (arr[left].val+arr[right].val<B)*/ {
                left++;
            }
        }
        long ans = 0;
        for (int i=0;i<N;i++) {
            if (arr[i].bind!=-1 && arr[i].bind!=i) {
                long pairs = Math.min(arr[i].count, arr[arr[i].bind].count);
                arr[i].count-=pairs;
                arr[arr[i].bind].count-=pairs;
                ans+=pairs;
            }
        }
        for (int i=0;i<N;i++) {
            if (arr[i].aind!=-1 && arr[i].aind!=i) {
                long pairs = Math.min(arr[i].count, arr[arr[i].aind].count);
                arr[i].count-=pairs;
                arr[arr[i].aind].count-=pairs;
                ans+=pairs;
            }
        }
        for (int i=0;i<N;i++) {
            if (arr[i].aind==i || arr[i].bind==i) {
                ans+=arr[i].count/2;
                arr[i].count=arr[i].count%2;
            }
        }
        pw.println(ans);
        pw.close();
        br.close();
    }
    static class Id implements Comparable<Id> {
        long count;
        long val;
        int aind, bind;
        public Id(String c, String v) {
            count = Long.parseLong(c);
            val = Long.parseLong(v);
            aind = bind = -1;
        }
        public boolean aone() {
            return (aind>-1 && bind==-1);
        }
        public boolean bone() {
            return (aind==-1 && bind>-1);
        }
        public int compareTo(Id i) {
            return Long.compare(val, i.val);
        }
    }
}