package cn.ccy.leetcode._2026._12;

import java.util.HashMap;
import java.util.Map;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/kth-distinct-string-in-an-array/?envType=daily-question&envId=2026-12-30">2053. 数组中第 K 个独一无二的字符串</a>
 * @since 2026/12/30 03:15
 */
public class KthDistinct {
    public static void main(String[] args) {

    }

    public String kthDistinct(String[] arr, int k) {
        // 维护 arr 中每个字符串的频数
        Map<String, Integer> freq = new HashMap<>();
        for (String s : arr) {
            freq.put(s, freq.getOrDefault(s, 0) + 1);
        }
        // 遍历 arr 寻找第 k 个独一无二的字符串
        for (String s : arr) {
            if (freq.get(s) == 1) {
                --k;
                if (k == 0) {
                    return s;
                }
            }
        }
        return "";
    }
}
