package cn.ccy.leetcode._2026._12;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/traffic-signal-color/description/?envType=daily-question&envId=2026-12-27">3894. 交通信号灯的颜色</a>
 * @since 2026/12/27 01:35
 */
public class TrafficSignal {
    public static void main(String[] args) {

    }

    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        }
        if (timer == 30) {
            return "Orange";
        }
        if (timer > 30 && timer <= 90) {
            return "Red";
        }
        return "Invalid";
    }
}
