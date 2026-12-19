package cn.ccy.leetcode._2026._12;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/check-if-string-is-a-prefix-of-array/?envType=daily-question&envId=2026-12-19">1961. 检查字符串是否为数组前缀</a>
 * @since 2026/12/19 20:50
 */
public class IsPrefixString {
    public static void main(String[] args) {

    }

    public boolean isPrefixString(String s, String[] words) {
        int sum = 0;
        for (String word : words) {
            sum += word.length();
            if (sum > s.length() || !word.equals(s.substring(sum - word.length(), sum))) {
                return false;
            }
            if (sum == s.length()) {
                return true;
            }
        }
        return false; // sum < s.length()
    }
}
