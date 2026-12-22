package cn.ccy.leetcode._2026._12;

import java.util.Arrays;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/total-appeal-of-a-string/?envType=daily-question&envId=2026-12-23">2262. 字符串的总引力</a>
 * @since 2026/12/23 02:02
 * ★★★★★ 2026cvd
 */
public class AppealSum {
    public static void main(String[] args) {

    }

    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        int n = s.length();
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            ans += (long) (i - last[c]) * (n - i);
            last[c] = i;
        }
        return ans;
    }

}
