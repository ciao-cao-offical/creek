package cn.ccy.leetcode._2026._12;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/minimum-average-difference/?envType=daily-question&envId=2026-12-08">2256. 最小平均差</a>
 * @since 2026/12/8 00:59
 */
public class MinimumAverageDifference {
    public static void main(String[] args) {

    }

    public int minimumAverageDifference(int[] nums) {
        int n = nums.length, ans = 0;
        long total = 0;
        for (int x : nums) {
            total += x;
        }
        long prefix = 0, minDiff = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            prefix += nums[i];
            long left = prefix / (i + 1);
            long right = i + 1 < n ? (total - prefix) / (n - i - 1) : 0;
            long diff = Math.abs(left - right);
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}
