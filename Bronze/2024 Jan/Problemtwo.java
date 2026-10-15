import java.util.*;
import java.io.*;

public class Problemtwo {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        int [] Arr;
        int N;
        TreeSet<Integer> Answers = new TreeSet<Integer>();
        for (int u=0;u<T;u++) {
            Answers.clear();
            N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            Arr = new int[N];
            for (int i=0;i<N;i++) {
                Arr[i] = Integer.parseInt(st.nextToken());
            }
            for (int i=0;i<N-2;i++) {
                if (Arr[i]==Arr[i+1] || Arr[i]==Arr[i+2]) {
                    Answers.add(Arr[i]);
                }
            }
            if (Arr[N-2]==Arr[N-1]) {Answers.add(Arr[N-1]);}
            if (Answers.size()==0) {pw.println(-1);}
            else if (Answers.size()==1) {pw.println(Answers.first());}
            else {
                for (int element : Answers) {
                    if (element!=Answers.last()) {pw.print(element + " ");}
                    else {pw.println(element);}
                }
            }
        }
        pw.close();
        br.close();
    }
}
