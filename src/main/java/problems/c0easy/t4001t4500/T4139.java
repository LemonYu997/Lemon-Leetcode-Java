package problems.c0easy.t4001t4500;

/**
 * 4139 质数差的最长子序列 I https://leetcode.cn/problems/longest-subsequence-with-prime-differences-i/description/
 * 给你一个整数数组 nums。
 * 如果 nums 的一个 子序列 中每一对 相邻 元素在原数组中的 下标 差值都是一个 质数 ，那么称它是一个好子序列。
 * 换句话说，如果一个子序列是 [nums[i1], nums[i2], ..., nums[ik]]，其中 i1 < i2 < ... < ik，
 * 那么对于每个 2 <= j <= k，ij - ij-1 必须是质数。
 * 仅包含单个元素的子序列总是被认为是好子序列。
 * 返回 nums 的 最长好子序列 的长度。
 *
 * 注意：
 *
 * 子序列 是指从另一个数组中删除一些或不删除元素，且不改变其余元素顺序而衍生出来的数组。
 * 质数 是指大于 1 的自然数，且只有 1 和它自身两个因数。
 *
 * 示例：
 * 输入1： nums = [5,20,11]
 * 输出1：2
 *
 * 输入2：nums = [12,5,10,13,15,6]
 * 输出2：3
 */
public class T4139 {
    /**
     * 社区解法：直接选择所有偶数下标即可
     */
    public int longestGoodSubsequence(int[] nums) {
        return (nums.length + 1) / 2;
    }
}
