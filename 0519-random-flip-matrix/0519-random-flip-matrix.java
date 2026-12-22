
import java.util.*;

class Solution {
    private int m, n;
    private int total;
    private Map<Integer, Integer> map;
    private Random random;

    public Solution(int m, int n) {
        this.m = m;
        this.n = n;
        this.total = m * n;
        this.map = new HashMap<>();
        this.random = new Random();
    }

    public int[] flip() {
        int index = random.nextInt(total);
        total--;

        int actual = map.getOrDefault(index, index);

        map.put(index, map.getOrDefault(total, total));

        return new int[]{actual / n, actual % n};
    }

    public void reset() {
        map.clear();
        total = m * n;
    }
}
