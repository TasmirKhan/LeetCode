class Solution {
    public int maxArea(int[] height) {
        int left = 0, right = height.length - 1;
        int max = -1;
        while(left < right){
            int min = Math.min(height[left], height[right]);
            int diff = right - left;
            max = Math.max(diff*min, max);
            if(height[left] == min) left++;
            else right--;
        }

        return max;
    }
}