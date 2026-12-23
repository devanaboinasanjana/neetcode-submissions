class Solution {
    public boolean hasDuplicate(int[] nums) {
        //Solution 1: Brute Force 
        //Use two loops to determine if there's a duplicate 
        //TC: O(N^2), SC: O(1)
        // for(int i=0; i< nums.length; i++) {
        //     for(int j=i+1; j<nums.length; j++) {
        //         if (nums[i] == nums[j]) return true;
        //     }
        // }
        // return false;
        //Solution 2: Better Solution 
        //Sort and then compare the neighbor element 
        //TC: O(NLOgN), SC: O(1)
        // Arrays.sort(nums);

        // for(int i=0; i<nums.length; i++) {
        //     if (i > 0 && nums[i-1] == nums[i]) return true;
        // }
        // return false;
        //Solution 3: Optimal Solution 
        //Use hash map / hash set to check if that element already exists 
        //TC: O(N), SC: O(N)
        //HashMap<Integer, Integer> map = new HashMap<>();
        Set<Integer> set = new HashSet<>();

        for(int i: nums) {
            if (set.contains(i)) return true;
            set.add(i);
        }

        return false;
    }
}