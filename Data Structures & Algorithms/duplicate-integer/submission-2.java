class Solution {
    public boolean hasDuplicate(int[] nums) {
        int len = nums.length;
        HashSet<Integer> hs = new HashSet<>();
        for( int i = 0; i < len; i++){
            if(hs.contains(nums[i]))
                return true;
            else
                hs.add(nums[i]);    
        }
        return false;    
    }
}