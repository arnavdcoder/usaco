import java.util.*;
import java.io.*;
import java.lang.*;

public class Angry {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int N = Integer.parseInt(br.readLine());
        ArrayList<Integer> Arr = new ArrayList<Integer>();
        for (int i=0;i<N;i++) {
           Arr.add(Integer.parseInt(br.readLine()));
        }
        br.close();
        Collections.sort(Arr);
        int ans = Integer.MIN_VALUE;
        for (int Cow : Arr) {
            int testans = leftBlast(Cow, Arr, 1);
            //System.out.println(Cow + " " + testans);
            testans+=rightBlast(Cow, Arr, 1);
            //System.out.println(testans);
            testans--;
            ans = Math.max(ans, testans);
        }
        pw.println(ans);
        pw.close();
    }
    public static int leftBlast(int element, ArrayList<Integer> ArrayList, int radius) {
        int answer = 1;
        int currindex = ArrayList.indexOf(element);
        for (int i=0;i<currindex;i++) {
            if ((ArrayList.get(i)+radius)>=element) {
                answer+=currindex-i-1;
                answer+=leftBlast(ArrayList.get(i), ArrayList, radius+1);
                break;
            }
        }
        return answer;
    }
    public static int rightBlast(int element, ArrayList<Integer> ArrayList, int radius) {
        int answer = 1;
        int currindex = ArrayList.indexOf(element);
        for (int i=ArrayList.size()-1;i>currindex;i--) {
            if ((element+radius)>=ArrayList.get(i)) {
                answer+=i-currindex-1;
                answer+=rightBlast(ArrayList.get(i), ArrayList, radius+1);
                break;
            }
        }
        return answer;
    }
}