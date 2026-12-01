package problems.c0easy.t4001t4500;

/**
 * 4111 统计一致子数组数目 I https://leetcode.cn/problems/count-consistent-subarrays-i/description/
 * 给你一个整数数组 nums。
 * 如果一个子数组中所有元素的 按位与 运算结果等于该子数组的 最小值 ，则称该子数组为 一致子数组 。
 * 返回 nums 中 一致子数组 的个数。
 * 子数组 是数组中一个连续、非空的元素序列。
 *
 * 示例：
 * 输入1：nums = [5,3,1,2]
 * 输出1：6
 *
 * 输入2：nums = [1,1,1]
 * 输出2：6
 *
 * 输入3：nums = [0]
 * 输出3：1
 */
public class T4111 {
    /**
     * 自己实现：暴力
     */
    public int countConsistent(int[] nums) {
        int ans = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int andValue = nums[i];
            int minValue = nums[i];
            for (int j = i; j < n; j++) {
                andValue &= nums[j];
                minValue = Math.min(minValue, nums[j]);
                if (andValue == minValue) {
                    ans++;
                }
            }
        }
        return ans;
    }
}
