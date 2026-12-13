package cn.ccy.leetcode._2026._12;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/count-fertile-pyramids-in-a-land/?envType=daily-question&envId=2026-12-14">2088. 统计农场中肥沃金字塔的数目</a>
 * @since 2026/12/14 00:15
 * ★★★★★ 2026cvd
 */
public class CountPyramids {
    public static void main(String[] args) {

    }

    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] f = new int[m][n];
        int ans = 0;

        // 金字塔
        for (int i = m - 1; i >= 0; --i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0) {
                    f[i][j] = -1;
                } else if (i == m - 1 || j == 0 || j == n - 1) {
                    f[i][j] = 0;
                } else {
                    f[i][j] = Math.min(Math.min(f[i + 1][j - 1], f[i + 1][j]), f[i + 1][j + 1]) + 1;
                    ans += f[i][j];
                }
            }
        }

        // 倒金字塔
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 0) {
                    f[i][j] = -1;
                } else if (i == 0 || j == 0 || j == n - 1) {
                    f[i][j] = 0;
                } else {
                    f[i][j] = Math.min(Math.min(f[i - 1][j - 1], f[i - 1][j]), f[i - 1][j + 1]) + 1;
                    ans += f[i][j];
                }
            }
        }

        return ans;
    }
}
