import java.util.*;
class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        //Create a hashmap to store numbers and their indices

        for(int i=0;i<nums.length;i++){
            // calculate complement through the numbers
            int complement = target - nums[i];  // 7 , 2

            //Check if complement is already in the map 
            if(map.containsKey(complement)){
                //if found, returns the indices of the commplement and number
                return new int[] {map.get(complement),i};    // when 2 here then {2=0}
            }

            //otherwise add the current number and it's index to the map
            map.put(nums[i],i);

        }
        // return and empty array if no solution is found
        return new int[]{};

    }
}