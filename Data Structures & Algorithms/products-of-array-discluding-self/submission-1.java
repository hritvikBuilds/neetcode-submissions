class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prd = 1;
        int idx = -1;
        int check = 0;
        for(int num : nums){
            if(num == 0){
                check++;
                continue;
            }    
            else    
                prd = prd * num;
        }
        if(check>1)
            return new int[nums.length];
        int[] output = new int[nums.length];
        for( int i = 0; i<nums.length; i ++){
            if(nums[i] == 0)
                output[i] = prd;
            else if(check == 0){
                output[i] = prd/nums[i];
            }    
            else
                output[i] = 0;
        }
        return output;
    }
}  
