class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);
        int min = Integer.MAX_VALUE;
        int n = arr.length;
        List<List<Integer>> ans  = new ArrayList<>();

        
        for(int i = 0; i<n-1; i++){
            int temp = Math.abs(arr[i]-arr[i+1]);
            if(temp<min){
                min = Math.min(min , temp);
                ans.clear();
                
                ans.add(new ArrayList<>(Arrays.asList(arr[i], arr[i+1])));
            }
            else if(temp==min){

                ans.add(new ArrayList<>(Arrays.asList(arr[i], arr[i+1])));

            }


        }
        return ans;
        
    }
}