class Solution {
    public int singleNumber(int[] nums) {
        // using xor;
        // using hashmap : increment value and return the asnwer using entryset iteration 
        // and using 2 for loops 


        // int xor = nums[0];
        // for(int i = 1 ; i<nums.length;i++){
        //     xor^=nums[i];
        // }
        // return xor;

        HashMap<Integer , Integer > map = new HashMap<>();
        for(int num : nums){
            map.put(num , map.getOrDefault(num, 0)+1);

        }

        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            if(entry.getValue()==1)return entry.getKey();

        }
        return -1;






    }
}