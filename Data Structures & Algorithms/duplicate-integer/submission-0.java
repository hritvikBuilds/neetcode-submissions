class Solution {
    public boolean hasDuplicate(int[] nums) {
        int len = nums.length;
        HashSet<Integer> hs = new HashSet<>();
        for( int i = 0; i < len; i++){
            hs.add(nums[i]);
        }
        if(hs.size() != len)
            return true;

        return false;    
    }
}