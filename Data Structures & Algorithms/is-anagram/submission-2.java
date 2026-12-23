class Solution {
    public boolean isAnagram(String s, String t) {
        //Solution 1: Brute Force 
        //Convert the strings to arrays, sort and check if they are equal
        //We can use two pointers on both strings to check 
        //TC: O(NLogN) SC: O(2N = N)
        // if (s.length() != t.length()) return false;
        // String[] sArr = s.split("");
        // String[] tArr = t.split("");

        // Arrays.sort(sArr);
        // Arrays.sort(tArr);

        // return Arrays.equals(sArr, tArr);
        //Solution 2: Better Approach 
        //Frequency Array for two strings and compare both the arrays 
        //Optimized way: One array to be used to increment and later decrement to confirm anagram 
        //TC: O(N) SC: O(N)/O(2N)
        // if (s.length() != t.length()) return false;
        // int[] freqArr = new int[26];

        // for(char c: s.toCharArray()) {
        //     freqArr[c-'a'] ++;
        // }

        // for(char c: t.toCharArray()) {
        //     freqArr[c-'a']--;
        // }

        // for(int i: freqArr) if (i != 0) return false;
        // return true;
        //Solution 3: Better Approach  
        //Use hashmaps to track the frequency for the characters
        //TC: O(N), SC: O(N)/O(2N)
        HashMap<Character, Integer> map = new HashMap<>();

        for(char c: s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for(char c: t.toCharArray()) {
            if (map.containsKey(c)) {
                if (map.get(c) > 1) map.put(c, map.get(c) - 1);
                else map.remove(c);
            } else {
                return false;
            }
        }
        System.out.println(map.isEmpty());
        return map.isEmpty();
    }
}
