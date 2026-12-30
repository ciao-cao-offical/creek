package cn.ccy.leetcode._2026._12;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/find-center-of-star-graph/?envType=daily-question&envId=2026-12-31">1791. 找出星型图的中心节点</a>
 * @since 2026/12/31 02:22
 */
public class FindCenter {
    public static void main(String[] args) {

    }

    public int findCenter(int[][] edges) {
        int n = edges.length + 1;
        int[] degrees = new int[n + 1];
        for (int[] edge : edges) {
            degrees[edge[0]]++;
            degrees[edge[1]]++;
        }
        for (int i = 1; ; i++) {
            if (degrees[i] == n - 1) {
                return i;
            }
        }
    }
}
