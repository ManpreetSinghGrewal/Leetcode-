class Solution {
    List<List<Integer>>list = new ArrayList<>();
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        ArrayList<Integer> temp = new ArrayList<>();
        backtrack(nums,temp,0);
        return list ;
    }
    public void backtrack(int[] nums,List<Integer>temp,int start){
        list.add(new ArrayList<>(temp));
        for(int i = start;i<nums.length;i++){
            if(i>start && nums[i] == nums[i-1])continue;
            temp.add(nums[i]);
            backtrack(nums,temp,i+1);
            temp.remove(temp.size()-1);
        }
    }
}