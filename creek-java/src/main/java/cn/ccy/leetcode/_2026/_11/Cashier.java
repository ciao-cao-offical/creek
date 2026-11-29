package cn.ccy.leetcode._2026._11;

import java.util.HashMap;
import java.util.Map;

/**
 * @author caochengyin
 * @version v 1.0.0
 * @see <a href="https://leetcode.cn/problems/apply-discount-every-n-orders/?envType=daily-question&envId=2026-11-30">1357. 每隔 n 个顾客打折</a>
 * @since 2026/11/30 00:43
 */
public class Cashier {
    public static void main(String[] args) {

    }

    private Map<Integer, Integer> price;
    private int n;
    private int discount;
    private int customId;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customId = 0;
        this.price = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            price.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customId++;
        double payment = 0.0;

        for (int i = 0; i < product.length; i++) {
            payment += price.get(product[i]) * amount[i];
        }

        if (customId % n == 0) {
            payment -= payment * discount / 100.0;
        }

        return payment;
    }
}
