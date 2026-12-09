package cn.ccy.leetcode._2026._12;

import java.util.HashMap;
import java.util.Map;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/replace-elements-in-an-array/?envType=daily-question&envId=2026-12-10">2295. 替换数组中的元素</a>
 * @since 2026/12/10 01:00
 */
public class ArrayChange {
    public static void main(String[] args) {

    }

    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < n; i++) {
            pos.put(nums[i], i);
        }

        for (int[] op : operations) {
            int x = op[0], y = op[1];
            int index = pos.get(x);
            nums[index] = y;
            pos.remove(x);
            pos.put(y, index);
        }

        return nums;
    }
}
