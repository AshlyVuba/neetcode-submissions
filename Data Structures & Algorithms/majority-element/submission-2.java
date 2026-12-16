class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer, Integer> seen = new HashMap<>();
        for( int num : nums){
        
            seen.put(num, seen.getOrDefault(num, 0) +1);
            
           if (seen.get(num) > nums.length / 2) return num;
            
    }
    return nums[0];
        }


        
    }
