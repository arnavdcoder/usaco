import java.util.*;
import java.io.*;

public class D {
    public static void main(String[] args) throws IOException {
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        char [] s = st.nextToken().toCharArray();
        int [] pabc = new int[s.length+1], 
        pacb = new int[s.length+1], 
        pbac = new int[s.length+1], 
        pbca = new int[s.length+1], 
        pcab = new int[s.length+1], 
        pcba = new int[s.length+1];
        for (int i=0;i<n;i++) {
            int [] arr = pabc;
            arr[i+1] = arr[i];
            char c = 'x';
            if (i%3==0) c = 'a';
            else if (i%3==1) c = 'b';
            else c = 'c';
            if (c!=s[i]) arr[i+1]++;
        }
        for (int i=0;i<n;i++) {
            int [] arr = pacb;
            arr[i+1] = arr[i];
            char c = 'x';
            if (i%3==0) c = 'a';
            else if (i%3==1) c = 'c';
            else c = 'b';
            if (c!=s[i]) arr[i+1]++;
        }
        for (int i=0;i<n;i++) {
            int [] arr = pbac;
            arr[i+1] = arr[i];
            char c = 'x';
            if (i%3==0) c = 'b';
            else if (i%3==1) c = 'a';
            else c = 'c';
            if (c!=s[i]) arr[i+1]++;
        }
        for (int i=0;i<n;i++) {
            int [] arr = pbca;
            arr[i+1] = arr[i];
            char c = 'x';
            if (i%3==0) c = 'b';
            else if (i%3==1) c = 'c';
            else c = 'a';
            if (c!=s[i]) arr[i+1]++;
        }
        for (int i=0;i<n;i++) {
            int [] arr = pcab;
            arr[i+1] = arr[i];
            char c = 'x';
            if (i%3==0) c = 'c';
            else if (i%3==1) c = 'a';
            else c = 'b';
            if (c!=s[i]) arr[i+1]++;
        }
        for (int i=0;i<n;i++) {
            int [] arr = pcba;
            arr[i+1] = arr[i];
            char c = 'x';
            if (i%3==0) c = 'c';
            else if (i%3==1) c = 'b';
            else c = 'a';
            if (c!=s[i]) arr[i+1]++;
        }
        for (int i=0;i<m;i++) {
            st = new StringTokenizer(br.readLine());
            int b =Integer.parseInt(st.nextToken())-1;
            int e = Integer.parseInt(st.nextToken());
            
            int min = pabc[e]-pabc[b];
            int [] arr = pacb;
            min = Math.min(min, arr[e]-arr[b]);
            arr = pbac;
            min = Math.min(min, arr[e]-arr[b]);
            arr = pbca;
            min = Math.min(min, arr[e]-arr[b]);
            arr = pcab;
            min = Math.min(min, arr[e]-arr[b]);
            arr = pcba;
            min = Math.min(min, arr[e]-arr[b]);
            pw.println(min);
        }
        /*System.out.println(Arrays.toString(pabc));
        System.out.println(Arrays.toString(pacb));
        System.out.println(Arrays.toString(pbac));
        System.out.println(Arrays.toString(pbca));
        System.out.println(Arrays.toString(pcab));
        System.out.println(Arrays.toString(pcba));*/
        pw.close();
    }
    public static int dif(char a, char b) {
        int toReturn = a-b;
        while (toReturn < 0) toReturn+=3;
        return toReturn;
    }
}
class Pair {
    int x;
    char c;
    public Pair(int x, char c) {
        this.x = x;
        this.c = c;
    }
}