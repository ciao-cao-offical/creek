package cn.ccy.leetcode._2026._12;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/match-substring-after-replacement/?envType=daily-question&envId=2026-12-09">2301. 替换字符后匹配</a>
 * @since 2026/12/9 00:14
 * ☆☆☆☆☆ 2026cvd
 */
public class MatchReplacement {
    public static void main(String[] args) {

    }

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        Map<Character, Set<Character>> mapping = new HashMap<>();
        for (char[] p : mappings) {
            mapping.computeIfAbsent(p[0], c -> new HashSet<>()).add(p[1]);
        }
        for (int i = 0; i < n - m + 1; i++) {
            for (int j = 0; j < m; j++) {
                if (s.charAt(i + j) != sub.charAt(j)
                        && (!mapping.containsKey(sub.charAt(j)) || !mapping.get(sub.charAt(j)).contains(s.charAt(i + j)))) {
                    break;
                }
                if (j == m - 1) {
                    return true;
                }
            }
        }
        return false;
    }
}
