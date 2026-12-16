class Solution {
    public int majorityElement(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();
        

        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0 )+1);
        }

        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            if(entry.getValue() *2> nums.length)return entry.getKey();

        }
        return -1;
    }
}