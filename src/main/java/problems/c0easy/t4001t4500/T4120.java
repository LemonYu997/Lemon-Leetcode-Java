package problems.c0easy.t4001t4500;

/**
 * 4120 统计优势元素的数量 https://leetcode.cn/problems/count-dominant-elements/description/
 * 给你一个整数数组 nums。
 * 如果 nums 中的某个元素 大于或等于 其相邻元素的平均值，则称它为 优势 元素。
 * nums[i] 的相邻元素是 nums[i - 1] 和 nums[i + 1]，仅在对应下标存在时计入。
 * 没有相邻元素的单个元素视为 优势 元素。
 * 返回 nums 中 优势 元素的数量。
 *
 * 示例：
 * 输入1：nums = [1,10,2]
 * 输出1：1
 *
 * 输入2：nums = [6,4,2]
 * 输出2：2
 *
 * 输入3：nums = [7]
 * 输出3：1
 */
public class T4120 {
    /**
     * 自己实现：根据题意模拟即可
     */
    public int countDominantElements(int[] nums) {
        int n = nums.length;
        int ans = 0;
        if (n == 1) {
            return 1;
        }

        for (int i = 0; i < n; i++) {
            int sum = 0;
            int count = 0;
            if (i - 1 >= 0) {
                sum += nums[i - 1];
                count++;
            }
            if (i + 1 < n) {
                sum += nums[i + 1];
                count++;
            }
            if (nums[i] >= ((double) sum / count)) {
                ans++;
            }
        }
        return ans;
    }

    /**
     * 社区解法：优化写法
     */
    public int countDominantElements1(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return 1;
        }
        int ans = 0;
        if (nums[0] >= nums[1]) {
            ans = 1;
        }
        for (int i = 1; i < n - 1; i++) {
            if (nums[i] * 2 >= nums[i - 1] + nums[i + 1]) {
                ans++;
            }
        }
        if (nums[n - 1] >= nums[n - 2]) {
            ans++;
        }
        return ans;
    }
}
