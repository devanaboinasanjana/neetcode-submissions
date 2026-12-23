class Solution {
    public int[] twoSum(int[] nums, int target) {
        //Solution 1: Brute Force 
        //Use nested loops to find the pair 
        //TC: O(N^2) SC: O(1)
        // for(int i=0; i<nums.length; i++) {
        //     for(int j=i+1; j<nums.length; j++) {
        //         if (nums[i] + nums[j] == target) return {i, j};
        //     }
        // }

        // return {-1, -1};

        //Solution 2: Precomputed values (works if it's boolean return value)
        //precompute target - nums[i] and if nums[i] + precomputed[i] == target return true 
        //TC: O(N) SC: O(N)
        // int[] preComputed = new int[nums.length];

        // for(int i=0; i<nums.length; i++) {
        //     preComputed = target - nums[i];
        // }

        // for(int i=0; i<nums.length; i++) {
        //     if (preComputed[i] + nums[i] == target) return true; 
        // }
        // return false;

        //Solution 3: Sort + two pointers 
        // Arrays.sort(nums);
        // int i=0, j = nums.length-1;
        // while (i < j) {
        //     int currSum = nums[i] + nums[j];
        //     if (currSum == target) return new int[]{i, j};
        //     else if (currSum > target) j--;
        //     else i++;
        // }

        // return return new int[]{-1 -1};

        //Solution 4: Optimal Solution : HashMap!
        //TC: O(N) SC: O(N)
        int[] result = new int[2];
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++) map.put(nums[i], i);

        for(int i=0; i<nums.length; i++) {
            int toFind = target - nums[i]; //this speeds up
            if (map.containsKey(toFind) && i != map.get(toFind)) {
                return new int[] {i, map.get(toFind)};
            }
        }

        return result;

        
    }
}
