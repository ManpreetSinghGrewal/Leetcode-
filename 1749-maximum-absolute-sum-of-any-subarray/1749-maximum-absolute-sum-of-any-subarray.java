class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int mp = nums[0];
        int mn =nums[0];
        int cp = nums[0];
        int cn=nums[0];
        for(int i =1;i<nums.length;i++){
            cp = Math.max(cp+nums[i],nums[i]);
            mp = Math.max(cp,mp);
            cn = Math.min(cn+nums[i],nums[i]);
            mn = Math.min(cn,mn);
        }
        return Math.max(mp,Math.abs(mn));
    }
}