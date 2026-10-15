import java.util.*;
import java.io.*;

public class Problemthree {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        long [] Arr = new long [N];
        for (int i=0;i<N;i++) {
            Arr[i] = Long.parseLong(st.nextToken());
        }
        long S = 0; long Add=0; long Sub = 0;
        if (Arr[0]>=0) {
            for (int i=1;i<N;i++) {
                S+=(Add-Sub);Arr[i]+=S;
                if (Arr[i]>(Arr[0]+i)) {
                    S-=Arr[i]-(Arr[0]+i);
                    Sub+=Arr[i] - (Arr[0]+i);
                } else if (Arr[i]<(Arr[0]+i)) {
                    S+=Arr[0] + i - Arr[i];
                    Add+=Arr[0]+i-Arr[i];
                }
                Arr[i] = Arr[0] + i;
            }
            pw.println(Add+Sub+1);
        }
        else {
            for (int i=1;i<N;i++) {
                S+=(Add-Sub);Arr[i]+=S;
                if (Arr[i]>(Arr[0]-i)) {
                    S-=Arr[i]-(Arr[0]-i);
                    Sub+=Arr[i] - (Arr[0]-i);
                } else if (Arr[i]<(Arr[0]-i)) {
                    S+=Arr[0] - i - Arr[i];
                    Add+=Arr[0]-i-Arr[i];
                }
                Arr[i] = Arr[0] - i;
            }
            pw.println(Add+Sub+1);
        }
        pw.close();
    }
}
