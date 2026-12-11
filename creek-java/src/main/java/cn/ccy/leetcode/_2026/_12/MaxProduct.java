package cn.ccy.leetcode._2026._12;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/maximum-product-of-three-elements-after-one-replacement/?envType=daily-question&envId=2026-12-12">3732. 一次替换后的三元素最大乘积</a>
 * @since 2026/12/12 01:27
 */
public class MaxProduct {
    public static void main(String[] args) {

    }

    public long maxProduct(int[] nums) {
        long mx = 0;
        long mx2 = 0;
        for (int x : nums) {
            long v = Math.abs((long) x);
            if (v > mx) {
                mx2 = mx;
                mx = v;
            } else if (v > mx2) {
                mx2 = v;
            }
        }
        return mx * mx2 * 100000L;
    }
}
