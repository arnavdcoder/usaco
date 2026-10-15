import java.util.*;
import java.io.*;

public class Email {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int M = Integer.parseInt(st.nextToken());
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());
            int [] locs = new int[N];
            st = new StringTokenizer(br.readLine());
            TreeSet<Integer> used = new TreeSet<Integer>();
            TreeMap<Integer, Integer> req = new TreeMap<Integer, Integer>();
            for (int i=0;i<M;i++) {
                req.put(i, 0);
            }
            for (int i=0;i<N;i++) {
                locs[i] = Integer.parseInt(st.nextToken())-1;
                req.put(locs[i], req.get(locs[i])+1);
                used.add(i);
            }
            PriorityQueue<Integer> emails = new PriorityQueue<Integer>(
                (a, b) -> Integer.compare(locs[a], locs[b])
            );
            Stack<Integer> left = new Stack<Integer>();
            int ind = 0;
            while (ind<K) {
                emails.add(ind);
                ind++;
            }
            int currLimit = K;
            int first = 0;
            boolean pos = true;
            boolean v = false;
            while (emails.size()>0 && pos) {
                while (emails.size()>0 && locs[emails.peek()]<currLimit) {
                    int index = emails.poll();
                    used.remove(index);
                    req.put(locs[index], req.get(locs[index])-1);
                    if (ind<N) {
                        emails.add(ind);
                        ind++;
                    } else if (!left.isEmpty()) {
                        emails.add(left.pop());
                    }
                }
                if (req.get(first)>0) {
                    if (v) pos = false;
                    v = true;
                    while (locs[emails.peek()]!=first && !used.isEmpty()) {
                        int num = used.pollFirst();
                        emails.remove(num);
                        left.push(num);
                        if (ind<N) {
                            emails.add(ind);
                            ind++;
                        } else {
                            pos = false;
                            break;
                        }
                    }
                }
                else {
                    v = false;
                    first++;
                    currLimit++;
                }
            }
            pos&=left.isEmpty()&&used.isEmpty();
            pw.println(pos ? "YES" : "NO");
            req.clear();
            emails.clear();
        }
        pw.close();
        br.close();
    }
}