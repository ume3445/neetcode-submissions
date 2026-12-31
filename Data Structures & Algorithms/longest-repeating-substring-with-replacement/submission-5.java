/*
3 min: read it, write your comments (approach, complexity, edge cases)
if empty just return 0

alright so some thigns that need to be kept in mind. This question is going to use a varying size sliding window. You will have an array count which will count everything at a certain character
as the right edge moves forward remove something as the left edge moves add something. Now these will move because of our formula cost = window length - count of most common characther. As long as cost is less than k and not equal to it you keep moving left forward/ When not you move right forward. Before right moves forward you save the window length and then you return the max window length the code was able to find
10 min: code
4 min: trace Example 2 by hand, then run it
3 min: fix bugs and submit
*/

class Solution {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int start = 0;
        int best = 0;

        for (int end = 0; end < s.length(); end++) {
            count[s.charAt(end) - 'A']++;
            while ((end - start + 1) - getMax(count) > k) {
                count[s.charAt(start) - 'A']--;
                start++;
            }
            best = Math.max(best, (end - start + 1));
        }
        
        return best;
    }

    private int getMax(int[] count){
        int max = 0;
        for (int i = 0; i < count.length; i++) {
            max = Math.max(max, count[i]);
        }
        return max;
    }
    
}
