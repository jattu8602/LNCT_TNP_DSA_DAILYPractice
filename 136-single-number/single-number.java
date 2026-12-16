class Solution {
    public int singleNumber(int[] nums) {

        // finally sorting 
        Arrays.sort(nums);
        for(int i = 0;i<nums.length-1;i+=2){
            if(nums[i]!=nums[i+1])return nums[i];
        }
        return nums[nums.length-1];





        // using mathematics 
        // int uniqueSum = 0;
        // int sum = 0;
        // HashSet<Integer> set = new HashSet<>();

        // for(int num:nums){
        //     sum+=num;
        //     if(set.add(num))uniqueSum+=num;
        // }
        // return (2*uniqueSum)-sum;

    



        // USING HASHSET 
        // HashSet<Integer> set = new HashSet<>();
        // for(int num : nums){
        //     if(set.contains(num))set.remove(num);
        //     else{
        //         set.add(num);
        //     }
            
        // }
        // return set.stream().findFirst().get();
        // for(int num:set)return num;
        // return -1;
        // Iterator<Integer> it = set.iterator();
        // return it.next();
        // return set.iterator().next();


        // using xor;
        // int xor = nums[0];
        // for(int i = 1 ; i<nums.length;i++){
        //     xor^=nums[i];
        // }
        // return xor;
// using hashmap : increment value and return the asnwer using entryset iteration 
        // HashMap<Integer , Integer > map = new HashMap<>();
        // for(int num : nums){
        //     map.put(num , map.getOrDefault(num, 0)+1);

        // }

        // for(Map.Entry<Integer, Integer> entry: map.entrySet()){
        //     if(entry.getValue()==1)return entry.getKey();

        // }
        // return -1;

         // and using 2 for loops 

        //  int n = nums.length;
        //  for(int i = 0;i<n ; i++){
        //     int count = 0 ; 
        //     for(int j = 0 ; j<n;j++){
        //         if(nums[i]==nums[j])count++;
        //     }
        //     if(count==1)return nums[i];
        //  }
        //  return -1;






    }
}