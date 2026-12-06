class Solution {
    public boolean isPalindrome(String s) {
        int start = 0 ;

        int end = s.length()-1;
        
        while(end > start){
            while(end > start && !Character.isLetterOrDigit(s.charAt(start)))start++;
            while(end > start && !Character.isLetterOrDigit(s.charAt(end)))end--;



            while(Character.toLowerCase(s.charAt(start))!=Character.toLowerCase(s.charAt(end)))return false;


            end--;
            start++;
            
            
        }
        return true;
    }
}