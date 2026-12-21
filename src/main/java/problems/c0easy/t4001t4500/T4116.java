package problems.c0easy.t4001t4500;

/**
 * 4116 下雨天安排伞 https://leetcode.cn/problems/assign-umbrella-on-rainy-days/description/
 * 给你一个长度为 n 的 二进制数组 rain，其中 rain[i] == 1 表示第 i 天下雨，rain[i] == 0 表示第 i 天不下雨。
 * Alice 和 Bob 在这 n 天里共用 一把伞。在每一天 i：
 * 对于 0 <= i < n - 1，如果 rain[i] == rain[i + 1] == 1，则 Alice 在第 i 天需要伞。
 * 如果 rain[i] == 1，则 Bob 需要伞。
 * 他们之中 至多一人 可以得到伞。
 * 如果只有一个人需要伞，则由这个人得到伞。
 * 如果 两人 都需要伞，则伞归目前为止得到伞次数 较少 的人。如果次数 相同，则伞归 Alice。
 * 如果两人都不需要伞，则没有人得到伞。
 * 一个人的计数只有在其得到伞的那一天才会 增加。初始时，两人的计数均为 0。
 *
 * 返回一个长度为 n 的字符串数组 answer，其中 answer[i] 为 "Alice"、"Bob" 或 "None"，表示第 i 天得到伞的人。
 * 二进制数组 是只包含 0 和 1 的数组。
 *
 * 示例：
 * 输入1：rain = [1,1,0,1,1]
 * 输出1：["Alice","Bob","None","Alice","Bob"]
 *
 * 输入2：rain = [0,1,0,1]
 * 输出2：["None","Bob","None","Bob"]
 */
public class T4116 {
    /**
     * 社区解法：根据题意模拟
     */
    public String[] assignUmbrella(int[] rain) {
        int n = rain.length;
        String[] ans = new String[n];
        int alice = 0;
        int bob = 0;

        for (int i = 0; i < n; i++) {
            if (rain[i] == 0) {
                ans[i] = "None";
            } else if (alice <= bob && i < n - 1 && rain[i + 1] > 0) {
                alice++;
                ans[i] = "Alice";
            } else {
                bob++;
                ans[i] = "Bob";
            }
        }

        return ans;
    }
}
