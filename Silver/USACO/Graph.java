class Edge {
    int id;
    int beg;
    int end;
    boolean bi;
    public Edge(int identify, int from, int to, boolean bid) {
        id = identify;
        beg = from;
        end = to;
        bi = bid;
    }
    public boolean equals(Edge e) {
        return id==e.id;
    } 
}
class Node {
    int id;
    int val;
    HashSet<Edge> adj, rev;
    static boolean bi;
    public Node(int id, int val) {
        this.id = id;
        this.val = val;
        adj = new HashSet<>();
        if (!bi) rev = new HashSet<>();
    }
    public Node() {
        adj = new HashSet<>();
        if (!bi) rev = new HashSet<>();
    }
    public void add(Edge e) {
        adj.add(e);
    }
    public void addr(Edge e) {
        rev.add(e);
    }
}
class Graph {
    Node [] arr;
    public Graph(int num, boolean bid) {
        arr = new Node[num];
        Node.bi = bid;
    }
    public void init(int inc, int val) {
        for (int i=0;i<arr.length;i++) arr[i] = new Node(i+inc, val);
    }
    public void init(int val) {
        for (int i=0;i<arr.length;i++) arr[i] = new Node(i, val);
    }
    public void addEdge(Edge e) {
        arr[e.beg].add(e);
        if (e.bi) arr[e.end].add(e);
        else if (Node.bi) arr[e.end].addr(e);
    }
}