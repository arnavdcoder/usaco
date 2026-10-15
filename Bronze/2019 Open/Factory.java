import java.util.*;
import java.io.*;

public class Factory {
    public static void main(String[] args) throws IOException{
        //BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedReader br = new BufferedReader(new FileReader("factory.in"));
        //PrintWriter pw = new PrintWriter(System.out);
        PrintWriter pw = new PrintWriter(new FileWriter("factory.out"));
        int N = Integer.parseInt(br.readLine());
        Station [] Stations = new Station[N+1];
        for (int i=0;i<N+1;i++) {
            Stations[i] = new Station(i, N);
        }
        StringTokenizer st;
        for (int i=0;i<N-1;i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            Stations[b].PTC.add(a);
        }
        int ans = -1;
        int visitedIndex = -1;
        for (int i=1;i<N+1;i++) {
            visitedIndex++;
            TreeSet<Integer> CheckList = new TreeSet<Integer>();
            boolean check = findStations(Stations[i], Stations, visitedIndex, CheckList, N);
            if (check) {ans = i;break;}
        }
        pw.println(ans);
        pw.close();
    }
    public static boolean findStations(Station end, Station [] Ss, int vAI, TreeSet<Integer> checkList, int reqLength) {
        boolean toReturn = false;
        if (end.visited[vAI]) {return false;}
        end.visited[vAI] = true;
        checkList.add(end.num);
        for (int element : end.PTC) {
            findStations(Ss[element], Ss, vAI, checkList, reqLength);
        }
        if (checkList.size()==reqLength) {
            toReturn = true;
        }
        return toReturn;
    }
}
final class Station {
    int num;
    TreeSet<Integer> PTC;
    boolean [] visited;
    public Station(int _num, int _N) {
        this.num = _num;
        this.PTC = new TreeSet<Integer>();
        this.visited = new boolean [_N];
        Arrays.fill(this.visited, false);
    }
}