class Solution { // 1 ms, faster than 85.57%
    public int trap(int[] height) {

        // Optimal Two pointer approach
        int n = height.length;
        int maxL = height[0], maxR = height[n-1];

        int l = 1, r = n-2;
        int ans = 0;
        while(l <= r){
            if(maxL < maxR){
                if(height[l] > maxL){
                    maxL= height[l];
                }else{
                    ans += maxL - height[l];
                }
                l++;
            }else{               
                if(height[r] > maxR){
                    maxR= height[r];
                }else{
                    ans += maxR - height[r];
                }
                r--;
            } }
        
        return ans;
        // int n = height.length;
        // int[] leftMax = new int[n], rightMax = new int[n];
        // for (int i = 1; i < n; i++)
        //     leftMax[i] = Math.max(height[i-1], leftMax[i-1]);
        // for (int i = n-2; i >= 0; i--)
        //     rightMax[i] = Math.max(height[i+1], rightMax[i+1]);

        // int ans = 0;
        // for (int i = 0; i < n; i++) {
        //     int waterLevel = Math.min(leftMax[i], rightMax[i]);
        //     if (waterLevel >= height[i]) ans += waterLevel - height[i];
        // }
        // return ans;
    }
}
