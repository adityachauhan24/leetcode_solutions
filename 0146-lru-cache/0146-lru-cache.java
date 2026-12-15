class LRUCache {
    private final int capacity;
    private final java.util.LinkedHashMap<Integer, Integer> map;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new java.util.LinkedHashMap<>();
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }

        int val = map.get(key);
        map.remove(key);
        map.put(key, val); // Wapas daalne se yeh line ke end mein chali jayegi
        return val;
    }

    public void put(int key, int value) {
        if (capacity <= 0) {
            return;
        }

        if (map.containsKey(key)) {
            map.remove(key);
        } else if (map.size() == capacity) {
            // Line ki sabse pehli (oldest) key nikalo aur delete karo
            int oldestKey = -1;
            for (int k : map.keySet()) {
                oldestKey = k;
                break;
            }
            map.remove(oldestKey);
        }

        map.put(key, value);
    }
}