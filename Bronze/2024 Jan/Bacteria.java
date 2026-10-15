import java.util.*;
import java.io.*;
import java.text.DecimalFormat;

public class Bacteria {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        double [] Arr = new double [N];
        double [] Arr2 = new double [N];
        for (int i=0;i<N;i++) {
            Arr[i] = Double.parseDouble(st.nextToken());
            Arr2[i] = Arr[i];
        }
        double S = 0; double Add=0; double Sub = 0;
        double ans1 = 0; double ans2 = Long.MAX_VALUE;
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
        }
        ans1 = Add+Sub+1;
        S = 0;Add=0;Sub=0;
        int index = 0;
        while (index<N && Arr2[index]==0) {index++;}
        int start = index;
        //System.out.println(Arr2[start] + " " + S + " " + Add + " " + Sub);
        for (int i=start;i<N;i++) {
            S+=(Add-Sub);
            //System.out.println(Arr2[i] + " " + S + " " + Add + " " + Sub);
            Arr2[i]+=S;
            //System.out.println(Arr2[i] + " " + S + " " + Add + " " + Sub);
            S-=Arr2[i];
            //System.out.println(Arr2[i] + " " + S + " " + Add + " " + Sub);
            if (Arr2[i]>0) {Sub+=Arr2[i];}
            else if (Arr2[i]<0) {Add-=Arr2[i];}
            //System.out.println(Arr2[i] + " " + S + " " + Add + " " + Sub);
            Arr2[i]=0;
        }
        ans2 = Add+Sub;
        ans2 = Math.abs(ans2);
        //System.out.println(ans2);
        pw.println(new DecimalFormat("#").format(Math.min(ans1, ans2)));
        //pw.println((long)ans1);
        pw.close();
    }
}
