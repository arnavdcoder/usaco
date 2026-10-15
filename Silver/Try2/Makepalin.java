import java.util.*;
import java.io.*;

public class Makepalin {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        for (int u=0;u<T;u++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int N = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            Num [] arr = new Num[N];
            st = new StringTokenizer(br.readLine());
            for (int i=0;i<N;i++) {
                arr[i] = new Num(Integer.parseInt(st.nextToken()), i);
            }
            Arrays.sort(arr, new V());
            int kth = arr[k-1].v;
            ArrayList<Num> numbers = new ArrayList<>();
            int ind=0;
            while (ind<N && arr[ind].v<=kth) 
                numbers.add(arr[ind++]);
            Collections.sort(numbers, new Id());
            int left = 0;
            int right = numbers.size()-1;
            int removed = 0;
            boolean possible = true;
            while (left<right && possible) {
                int leftv = numbers.get(left).v;
                int rightv = numbers.get(right).v;
                if (leftv==rightv) {
                    left++; right--;
                } else if (leftv==kth) {
                    left++;
                    removed++;
                } else if (rightv==kth) {
                    right--;
                    removed++;
                } else {
                    possible = false;
                }
            }
            if (numbers.size()-removed<k-1)
                possible = false;
            pw.println(possible?"yes":"no");
        }
        pw.close();
    }
}
class Num {
    int id, v;
    public Num(int v, int i) {
        this.v = v;
        this.id = i;
    }
}
class V implements Comparator<Num> {
    public int compare(Num one, Num two) {
        if (one.v!=two.v) 
            return Integer.compare(one.v, two.v);
        else
            return Integer.compare(one.id, two.id);
    }
}
class Id implements Comparator<Num> {
    public int compare(Num one, Num two) {
        if (one.id!=two.id) 
            return Integer.compare(one.id, two.id);
        else
            return Integer.compare(one.v, two.v);
    }
}