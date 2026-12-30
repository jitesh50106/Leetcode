class Solution {
    public int[] shuffle(int[] nums, int n) {
        int ans[] = new int[nums.length];
        int c =0;
        for(int i =0;i<n;i++){
            ans[c] = nums[i];
            ans[c+1]=nums[i+n];
            c+=2;
        }
        return ans;
    }
}