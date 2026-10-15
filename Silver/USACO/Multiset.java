class Multiset<T> {
    TreeMap<T, Integer> map;
    int fullSize;
    public Multiset() {
        map = new TreeMap<>();
        fullSize = 0;
    }
    public Multiset(TreeMap<T, Integer> og) {
        map = (TreeMap<T, Integer>)og.clone();
    }
    public Multiset(Comparator<T> comp) {
        map = new TreeMap<>(comp);
        fullSize = 0;
    }
    public Multiset<T> clone() {
        Multiset<T> m = new Multiset<>(map);
        m.setFullSize(fullSize);
        return m;
    }
    public int size() {
        return map.size();
    }
    public void clear() {
        map.clear();
        fullSize = 0;
    }
    public void add(T element) {
        if (map.containsKey(element)) map.put(element, map.get(element)+1);
        else map.put(element, 1);
        fullSize++;
    }
    public void remove(T element) {
        if (map.get(element)>1) map.put(element, map.get(element)-1);
        else map.remove(element);
        fullSize--;
    }
    public int getFreq(T element) {
        return map.get(element);
    }
    public T floor(T element) {
        return map.floorKey(element);
    }
    public T lower(T element) {
        return map.lowerKey(element);
    }
    public T higher(T element) {
        return map.higherKey(element);
    }
    public T ceil(T element) {
        return map.ceilingKey(element);
    }
    public Set<T> keys() {
        return map.keySet();
    }
    public int fullSize() {
        return fullSize;
    }
    public void setFullSize(int f) {
        fullSize = f;
    }
    public boolean contains(int val) {
        return map.containsKey(val);
    }
}