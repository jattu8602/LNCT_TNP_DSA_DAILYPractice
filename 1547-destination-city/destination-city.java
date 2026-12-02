class Solution {
    public String destCity(List<List<String>> paths) {
        int n = paths.size();
        if(n==1){
            
            return paths.get(n-1).get(1);

        }
        HashSet<String> set = new HashSet<>();
        for(int i = 0 ; i<n;i++){
            set.add(paths.get(i).get(0));
        }



        for(int i = 0;i<n;i++){
            
            if(!set.contains(paths.get(i).get(1))){
                return paths.get(i).get(1);

            }

            

        }
        return null;

        
    }
}