package cn.ccy.leetcode._2026._12;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/replace-all-digits-with-characters/?envType=daily-question&envId=2026-12-13">1844. 将所有数字用字符替换</a>
 * @since 2026/12/13 02:35
 */
public class ReplaceDigits {
    public static void main(String[] args) {

    }

    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        for (int i = 1; i < arr.length; i += 2) {
            arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
        }
        return new String(arr);
    }
}
