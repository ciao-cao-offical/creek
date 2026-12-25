package cn.ccy.leetcode._2026._12;

import java.util.ArrayList;
import java.util.List;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/toggle-light-bulbs/?envType=daily-question&envId=2026-12-26">3842. 切换打开灯泡</a>
 * @since 2026-12-26 01:38
 */
public class ToggleLightBulbs {
    public static void main(String[] args) {

    }

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];
        List<Integer> ans = new ArrayList<>();
        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }
        for (int i = 1; i <= 100; ++i) {
            if (on[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}
