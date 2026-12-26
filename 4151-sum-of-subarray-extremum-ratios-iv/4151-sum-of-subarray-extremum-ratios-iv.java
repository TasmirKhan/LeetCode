
import java.util.*;

class Solution {

    int[][] st;
    int[] log;

    // Range Maximum Query in O(1)
    int rangeMax(int l, int r) {

        int k = log[r - l + 1];

        return Math.max(
            st[k][l],
            st[k][r - (1 << k) + 1]
        );
    }

    // Rightmost index in [L, i-1] with value >= target
    int findLeftBlock(int L, int i, int target) {

        int lo = L;
        int hi = i - 1;
        int ans = -1;

        while (lo <= hi) {

            int mid = lo + (hi - lo) / 2;

            if (rangeMax(mid, i - 1) >= target) {
                ans = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return ans;
    }

    // Leftmost index in [i+1, R] with value >= target
    int findRightBlock(int i, int R, int target, int n) {

        int lo = i + 1;
        int hi = R;
        int ans = n;

        while (lo <= hi) {

            int mid = lo + (hi - lo) / 2;

            if (rangeMax(i + 1, mid) >= target) {
                ans = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }

        return ans;
    }

    public long extremumRatioSum(int[] nums) {

        int n = nums.length;

        // Required variable
        int[] pelunaviro = nums;

        int maxVal = 0;

        for (int x : nums) {
            maxVal = Math.max(maxVal, x);
        }

        // --------------------------------
        // STEP 1: Build Sparse Table
        // --------------------------------

        log = new int[n + 1];

        for (int i = 2; i <= n; i++) {
            log[i] = log[i / 2] + 1;
        }

        int K = log[n] + 1;

        st = new int[K][n];

        for (int i = 0; i < n; i++) {
            st[0][i] = nums[i];
        }

        for (int k = 1; k < K; k++) {

            int len = 1 << k;
            int half = len >> 1;

            for (int i = 0; i + len <= n; i++) {

                st[k][i] = Math.max(
                    st[k - 1][i],
                    st[k - 1][i + half]
                );
            }
        }

        // --------------------------------
        // STEP 2: Find minimum boundaries
        // --------------------------------

        int[] prev = new int[n];
        int[] next = new int[n];

        int[] stack = new int[n];
        int top = -1;

        // Previous smaller
        for (int i = 0; i < n; i++) {

            while (top >= 0 &&
                   nums[stack[top]] > nums[i]) {
                top--;
            }

            prev[i] = (top == -1) ? -1 : stack[top];

            stack[++top] = i;
        }

        // Next smaller
        top = -1;

        for (int i = n - 1; i >= 0; i--) {

            while (top >= 0 &&
                   nums[stack[top]] > nums[i]) {
                top--;
            }

            next[i] = (top == -1) ? n : stack[top];

            stack[++top] = i;
        }

        // --------------------------------
        // STEP 3: Calculate answer
        // --------------------------------

        long ans = 0;

        for (int i = 0; i < n; i++) {

            int x = nums[i];

            int L = prev[i] + 1;
            int R = next[i] - 1;

            // All subarrays where nums[i] is minimum
            long total =
                (long)(i - L + 1) * (R - i + 1);

            // k = 1 always contributes 1
            ans += total;

            // Consider all remaining multiples
            for (int k = 2; k <= maxVal / x; k++) {

                int target = k * x;

                // Find nearest blocking positions
                int lb = findLeftBlock(L, i, target);

                int rb = findRightBlock(i, R, target, n);

                // Valid range where all values < target
                int lo = (lb == -1) ? L : lb + 1;
                int hi = (rb == n) ? R : rb - 1;

                // Subarrays whose maximum is < target
                long smaller =
                    (long)(i - lo + 1) * (hi - i + 1);

                // Subarrays whose maximum is >= target
                ans += total - smaller;
            }
        }

        return ans;
    }
}
