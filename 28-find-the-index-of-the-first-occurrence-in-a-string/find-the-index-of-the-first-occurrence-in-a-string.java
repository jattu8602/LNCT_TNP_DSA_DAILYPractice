class Solution {
    public int strStr(String haystack, String needle) {
        int m = haystack.length();
        int n = needle.length();
        int idx = -1;
        

        for(int i = 0 ; i<m-n+1;i++){
            int j;
            
            for(j = 0 ; j<n;j++ ){
                
            if(haystack.charAt(i+j)==needle.charAt(j)){
                
            }
            else{
                break;
            }

            

             }
             if(j==n)return i;
            
        }

        return idx;

        
    }
}