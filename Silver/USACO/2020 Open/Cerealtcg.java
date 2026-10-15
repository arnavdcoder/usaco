import java.util.*;
import java.io.*;

public class Cerealtcg {
    public static void main(String[] args) throws IOException {
        int N = (int)(Math.random()*10) + 3;
        int M = (int)(Math.random()*2) + 3;
        System.out.println(N+" "+M);
        for (int i=0;i<N;i++) {
            int first = (int)(Math.random()*M) + 1;
            int second = (int)(Math.random()*M) + 1;
            while (second==first) second = (int)(Math.random()*M) + 1;
            System.out.println(first + " " + second);
        }
    }
}