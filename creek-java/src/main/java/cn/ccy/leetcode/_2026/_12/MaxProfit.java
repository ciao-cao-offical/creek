package cn.ccy.leetcode._2026._12;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/maximum-profit-from-valid-topological-order-in-dag/?envType=daily-question&envId=2026-12-29">3530. 有向无环图中合法拓扑排序的最大利润</a>
 * @since 2026/12/29 00:26
 * ★★★★★ 2026cvd
 */
public class MaxProfit {
    public static void main(String[] args) {

    }

    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int[] f = new int[1 << n];
        java.util.Arrays.fill(f, -1);
        f[0] = 0;
        for (int s = 0; s < (1 << n); ++s) {
            if (f[s] == -1) {
                continue;
            }
            int pos = Integer.bitCount(s) + 1;
            for (int v = 0; v < n; ++v) {
                if (((s >> v) & 1) == 1 || (s & pre[v]) != pre[v]) {
                    continue;
                }
                int t = s | (1 << v);
                f[t] = Math.max(f[t], f[s] + pos * score[v]);
            }
        }
        return f[(1 << n) - 1];
    }
}
