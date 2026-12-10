class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int diff = -1;
        int i = 0;
        for(i = 0; i < nums.length; i++){
            diff = target - nums[i];
            if(map.containsKey(diff))
                break;
            else 
                map.put(nums[i],i);   
        }
        return new int[]{map.get(diff), i};
    }
}
