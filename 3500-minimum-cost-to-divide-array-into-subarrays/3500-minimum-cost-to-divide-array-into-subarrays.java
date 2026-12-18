class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] s = new long[n + 1], c = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            s[i] = s[i - 1] + nums[i - 1];
            c[i] = c[i - 1] + cost[i - 1];
        }

        long inf = Long.MAX_VALUE / 4;
        long[] dp = new long[n + 1];
        java.util.Arrays.fill(dp, inf);
        dp[0] = 0;

        long ans = inf;

        for (int t = 1; t <= n; t++) {
            long[] ndp = new long[n + 1];
            java.util.Arrays.fill(ndp, inf);

            long[] m = new long[n + 1];
            long[] b = new long[n + 1];
            int head = 0, tail = 0;

            for (int i = t; i <= n; i++) {
                int j = i - 1;

                if (dp[j] != inf) {
                    long nm = -c[j], nb = dp[j];

                    while (tail - head >= 2) {
                        long x = (b[tail - 1] - b[tail - 2])
                               * (m[tail - 1] - nm);
                        long y = (nb - b[tail - 1])
                               * (m[tail - 2] - m[tail - 1]);

                        if (x >= y) tail--;
                        else break;
                    }

                    m[tail] = nm;
                    b[tail] = nb;
                    tail++;
                }

                long x = s[i] + (long) k * t;

                while (tail - head >= 2 &&
                       m[head + 1] * x + b[head + 1]
                       <= m[head] * x + b[head]) {
                    head++;
                }

                if (tail > head) {
                    ndp[i] = x * c[i] + m[head] * x + b[head];
                }
            }

            ans = Math.min(ans, ndp[n]);
            dp = ndp;
        }

        return ans;
    }
}