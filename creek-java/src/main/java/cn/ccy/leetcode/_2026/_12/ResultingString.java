package cn.ccy.leetcode._2026._12;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/resulting-string-after-adjacent-removals/?envType=daily-question&envId=2026-12-05">3561. 移除相邻字符</a>
 * @since 2026/12/5 00:10
 */
public class ResultingString {
    public static void main(String[] args) {

    }

    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (st.length() > 0) {
                int d = Math.abs(st.charAt(st.length() - 1) - c);
                if (d == 1 || d == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }
            st.append(c);
        }
        return st.toString();
    }
}
