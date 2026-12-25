package problems.c0easy.t4001t4500;

/**
 * 4134 K 步数组模拟 https://leetcode.cn/problems/k-step-array-simulation/description/
 * 给你一个长度为 n 的整数数组 nums 和一个整数 k。
 * 初始时，updated 是 nums 的一个副本。
 * 每一步都根据 nums 修改 updated。对于每个下标 i，分别应用以下规则：
 * 如果 i > 0 且 nums[i] > nums[i - 1]，则将 updated[i] 加 1。
 * 如果 i < n - 1 且 nums[i] <= nums[i + 1]，则将 updated[i] 减 1。
 * 所有更新都 同时 进行，每一处的变化都仅根据当前数组 nums 中的值确定。
 * 计算出当前步骤的 updated 数组后，令 nums = updated，供下一步使用。
 * 返回 恰好 执行 k 步后的 nums。
 *
 * 示例：
 * 输入1：nums = [3,1,2,4,2], k = 1
 * 输出1：[3,0,2,5,2]
 *
 * 输入2：nums = [1,1,2,2], k = 2
 * 输出2：[-1,-1,2,2]
 */
public class T4134 {
    /**
     * 社区解法：两次遍历
     */
    public int[] simulateArray(int[] nums, int k) {
        // 先执行一次解决相邻数值一致时的情况
        nums = simulate(nums, 1);
        // 波峰波谷稳定后可一次性处理
        nums = simulate(nums, k - 1);
        return nums;
    }

    private int[] simulate(int[] nums, int k) {
        int n = nums.length;
        int[] updated = nums.clone();
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            if (i > 0 && x > nums[i - 1]) {
                updated[i] += k;
            }
            if (i < n - 1 && x <= nums[i + 1]) {
                updated[i] -= k;
            }
        }
        return updated;
    }
}
