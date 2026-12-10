class Solution {
    public int maxArea(int[] heights) {
        int area = 0;
        int max = 0;
        int breadth = 0;
        int i = 0;
        int j = heights.length - 1;
        while(i < j){
            breadth = j-i;
            if(heights[i] > heights[j]){
                area = heights[j]*breadth;
                j--;    
            }
            else{
                area = heights[i]*breadth;
                i++;
            }
            if(area > max)  
                    max = area;
        }
        return max;
    }
}
