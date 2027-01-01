/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/second-largest-digit-in-a-string/?envType=daily-question&envId=2027-01-02">1796. 字符串中第二大的数字</a>
 * @since 2027/1/2 00:08
 */
public class SecondHighest {
    public static void main(String[] args) {

    }

    public int secondHighest(String s) {
        int first = -1, second = -1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                int num = c - '0';
                if (num > first) {
                    second = first;
                    first = num;
                } else if (num < first && num > second) {
                    second = num;
                }
            }
        }
        return second;
    }
}
