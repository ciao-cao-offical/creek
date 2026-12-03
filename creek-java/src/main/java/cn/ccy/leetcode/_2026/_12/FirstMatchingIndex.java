package cn.ccy.leetcode._2026._12;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/first-matching-character-from-both-ends/?envType=daily-question&envId=2026-12-04">3884. 双端字符匹配</a>
 * @since 2026/12/4 01:44
 */
public class FirstMatchingIndex {
    public static void main(String[] args) {

    }

    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i <= n / 2; i++) {
            if (s.charAt(i) == s.charAt(n - 1 - i)) {
                return i;
            }
        }
        return -1;
    }
}
