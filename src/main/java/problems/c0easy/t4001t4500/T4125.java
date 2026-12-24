package problems.c0easy.t4001t4500;

import java.util.HashSet;
import java.util.Set;

/**
 * 4125 找出镜像例外 https://leetcode.cn/problems/find-the-mirror-exception/description/
 * 给你一个整数数组 nums。
 * 如果将 nums 中某个整数的各位数字反转（忽略反转后的前导零）后，得到的整数不在 nums 中，那么该整数是一个 镜像例外。
 * 返回镜像例外的 值。如果不存在镜像例外，则返回 -1。
 * 题目保证，在 nums 中至多有一个值是镜像异常的，即使该值出现多次。
 *
 * 示例：
 * 输入1：nums = [19,18,18,18,91]
 * 输出1：18
 *
 * 输入2：nums = [7]
 * 输出2：-1
 */
public class T4125 {
    /**
     * 自己实现：使用 Set
     */
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<Integer>();

        for (int num : nums) {
            set.add(num);
        }

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            // 翻转
            StringBuilder sb = new StringBuilder();
            while (num > 0) {
                sb.append(num % 10);
                num /= 10;
            }
            int tar = Integer.parseInt(sb.toString());
            if (!set.contains(tar)) {
                return nums[i];
            }
        }

        return -1;
    }

    /**
     * 社区解法：不用字符串，优化写法
     */
    public int findMirrorException1(int[] nums) {
        Set<Integer> set = new HashSet<Integer>();
        for (int num : nums) {
            set.add(num);
        }

        for (int num : nums) {
            int rev = 0;
            for (int x = num; x > 0; x /= 10) {
                rev = rev * 10 + x % 10;
            }
            if (!set.contains(rev)) {
                return num;
            }
        }

        return -1;
    }
}