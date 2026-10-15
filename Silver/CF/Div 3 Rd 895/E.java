import java.util.*;
import java.io.*;

public class E {
    public static void main(String[] args) throws IOException {
        //I used https://www.codeconvert.ai/java-to-c++-converter to convert my java code to c++
        //My java code got TLE on Test Case 3
        //The c++ converted code was accepted
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int T = Integer.parseInt(br.readLine());
        StringTokenizer st;
        long [] Arr;
        long [] Prefix;
        for (int u=0;u<T;u++) {
            int N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            Arr = new long [N];
            for (int i=0;i<N;i++) {
                Arr[i] = Long.parseLong(st.nextToken());
            }
            st = new StringTokenizer(br.readLine());
            String s = st.nextToken();
            long g0 = 0; long g1 = 0;
            Prefix = new long[N+1];
            Prefix[0] = 0;
            for (int i=1;i<N+1;i++) {
                Prefix[i] = Prefix[i-1]^Arr[i-1];
                if (s.charAt(i-1)=='0') g0^=Arr[i-1];
                else g1^=Arr[i-1];
            }
            //pw.println(g0 + " " + g1);
            int Q = Integer.parseInt(br.readLine());
            String ans = "";
            for (int w=0;w<Q;w++) {
                st = new StringTokenizer(br.readLine());
                int type = Integer.parseInt(st.nextToken());
                if (type==2) {
                    int num = Integer.parseInt(st.nextToken());
                    if (num==0) ans+=" "+g0;
                    else ans+=" "+g1;
                } else {
                    int l = Integer.parseInt(st.nextToken());
                    int r = Integer.parseInt(st.nextToken());
                    long val = Prefix[r]^Prefix[l-1];
                    g0^=val;g1^=val;
                }
            }
            if (ans.length()>0) pw.println(ans.substring(1));
            else pw.println(ans);
        }
        pw.close();br.close();
    }
}
/*
Converted C++ Code:

#include <iostream>
#include <vector>
#include <string>
#include <sstream>

using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);
    
    int T;
    cin >> T;
    cin.ignore();
    
    for (int u = 0; u < T; u++) {
        int N;
        cin >> N;
        cin.ignore();
        
        vector<long> Arr(N);
        for (int i = 0; i < N; i++) {
            cin >> Arr[i];
        }
        
        string s;
        cin >> s;
        
        long g0 = 0, g1 = 0;
        vector<long> Prefix(N + 1, 0);
        
        for (int i = 1; i <= N; i++) {
            Prefix[i] = Prefix[i - 1] ^ Arr[i - 1];
            if (s[i - 1] == '0') g0 ^= Arr[i - 1];
            else g1 ^= Arr[i - 1];
        }
        
        int Q;
        cin >> Q;
        cin.ignore();
        
        string ans;
        for (int w = 0; w < Q; w++) {
            int type;
            cin >> type;
            if (type == 2) {
                int num;
                cin >> num;
                if (num == 0) ans += " " + to_string(g0);
                else ans += " " + to_string(g1);
            } else {
                int l, r;
                cin >> l >> r;
                long val = Prefix[r] ^ Prefix[l - 1];
                g0 ^= val;
                g1 ^= val;
            }
        }
        
        if (!ans.empty()) cout << ans.substr(1) << endl;
        else cout << ans << endl;
    }
    
    return 0;
}
 */