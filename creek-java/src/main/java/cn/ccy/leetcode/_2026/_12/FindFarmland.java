package cn.ccy.leetcode._2026._12;

import java.util.ArrayList;
import java.util.List;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/find-all-groups-of-farmland/?envType=daily-question&envId=2026-12-15">1992. 找到所有的农场组</a>
 * @since 2026/12/15 00:03
 */
public class FindFarmland {
    public static void main(String[] args) {

    }

    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 0 || (i > 0 && land[i - 1][j] == 1) ||
                        (j > 0 && land[i][j - 1] == 1)) {
                    continue;
                }
                int r = i, c = j;
                while (r + 1 < m && land[r + 1][j] == 1) {
                    r++;
                }
                while (c + 1 < n && land[i][c + 1] == 1) {
                    c++;
                }
                ans.add(new int[]{i, j, r, c});
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}
