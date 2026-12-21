package cn.ccy.leetcode._2026._12;

import java.util.Arrays;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/minimum-deletions-for-at-most-k-distinct-characters/?envType=daily-question&envId=2026-12-22">3545. 不同字符数量最多为 K 时的最少删除数</a>
 * @since 2026/12/22 01:46
 */
public class MinDeletion {
    public static void main(String[] args) {

    }

    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            cnt[c - 'a']++;
        }
        Arrays.sort(cnt);
        int sum = 0;
        for (int i = 0; i < 26 - k; i++) {
            sum += cnt[i];
        }
        return sum;
    }
}
