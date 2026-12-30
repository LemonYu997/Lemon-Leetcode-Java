package problems.c0easy.t4001t4500;

/**
 * 4144 子数组极值比之和 I https://leetcode.cn/problems/sum-of-subarray-extremum-ratios-i/description/
 * 给你一个整数数组 nums。
 * 对于一个 子数组，设：
 * mx 为子数组的 最大值。
 * mn 为子数组的 最小值。
 * 子数组的 极值比 定义为 mx / mn，其中除法是 精确 执行的，不进行四舍五入。例如，3 / 2 = 1.5 且 7 / 4 = 1.75。
 *
 * 返回 nums 所有子数组的 极值比 之和。
 *
 * 与真实答案误差在 10-5 以内的答案将被接受。标准的 64 位浮点数类型
 * （如 C++ 和 Java 中的 double，JavaScript 中的 Number，以及 Python 中的 float）具有足够的精度来满足此误差范围。
 *
 * 子数组 是数组中连续且非空的元素序列。
 *
 * 示例：
 * 输入1：nums = [1,3,2]
 * 输出1：10.50000
 *
 * 输入2：nums = [3,7]
 * 输出2：4.33333
 */
public class T4144 {
    /**
     * 自己实现：暴力解法
     */
    public double extremumRatioSum(int[] nums) {
        int n = nums.length;
        double ans = 0;

        for (int i = 0; i < n; i++) {
            int max = Integer.MIN_VALUE;
            int min = Integer.MAX_VALUE;
            for (int j = i; j < n; j++) {
                max = Math.max(max, nums[j]);
                min = Math.min(min, nums[j]);
                ans += (double) max / min;
            }
        }
        return ans;
    }
}
