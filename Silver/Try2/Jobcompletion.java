import java.util.*;
import java.io.*;

public class Jobcompletion {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            long t = 0;
            Job [] arr = new Job[N];
            PriorityQueue<Job> pq = new PriorityQueue<>(new T());
            for (int i=0;i<N;i++) {
                st = new StringTokenizer(br.readLine());
                arr[i] = new Job(st.nextToken(), st.nextToken());
            }
            Arrays.sort(arr, new Sum());
            for (int i=0;i<N;i++) {
                t+=arr[i].t;
                pq.add(arr[i]);
                while (t>arr[i].t+arr[i].s) {
                    Job longest = pq.poll();
                    t-=longest.t;
                }
            }
            pw.println(pq.size());
        }
        pw.close();
    }
    static class Job {
        long s, t;
        public Job(String s, String t) {
            this.s = Long.parseLong(s);
            this.t = Long.parseLong(t);
        }
    }
    static class Sum implements Comparator<Job> {
        public int compare(Job i, Job j) {
            return Long.compare(i.t+i.s, j.t+j.s);
        }
    }
    static class T implements Comparator<Job> {
        public int compare(Job i, Job j) {
            return Long.compare(j.t, i.t);
        }
    }
}
