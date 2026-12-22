
import java.util.*;

class Solution {
    Map<Integer, Integer> map = new HashMap<>();
    int maxFreq = 0;

    public int[] findFrequentTreeSum(TreeNode root) {
        dfs(root);

        List<Integer> result = new ArrayList<>();

        for (int sum : map.keySet()) {
            if (map.get(sum) == maxFreq) {
                result.add(sum);
            }
        }

        int[] ans = new int[result.size()];

        for (int i = 0; i < result.size(); i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }

    private int dfs(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int sum = root.val + dfs(root.left) + dfs(root.right);

        int freq = map.getOrDefault(sum, 0) + 1;
        map.put(sum, freq);

        maxFreq = Math.max(maxFreq, freq);

        return sum;
    }
}
