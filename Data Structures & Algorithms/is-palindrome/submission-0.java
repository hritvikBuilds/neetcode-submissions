class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^a-zA-Z0-9]", "");
        s = s.toLowerCase();
        //System.out.print(s);
        int first = 0;
        int last = s.length()-1;
        int count = 1;
        while(first < last){
            if(s.charAt(first) == s.charAt(last)){
                //System.out.print(count);
                count++;
                first++;
                last--;
                continue;
            }    
            else 
                return false;    
        }
        return true;
    }
}
