package cn.ccy.leetcode._2026._12;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/?envType=daily-question&envId=2026-12-16">3738. 替换至多一个元素后最长非递减子数组</a>
 * @since 2026/12/16 01:03
 */
public class LongestSubarray {
    public static void main(String[] args) {

    }

    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int ans = 1, pre = 0;
        int l = 0;
        while (l < n) {
            int r = l;
            while (r + 1 < n && nums[r] <= nums[r + 1]) {
                r++;
            }
            int length = r - l + 1;
            ans = Math.max(ans, Math.min(n, length + 1));
            if (l > 0 && (pre == 1 || length == 1 || nums[l - 2] <= nums[l] || nums[l - 1] <= nums[l + 1])) {
                ans = Math.max(ans, pre + length);
            }
            pre = length;
            l = r + 1;
        }
        return ans;
    }
}
