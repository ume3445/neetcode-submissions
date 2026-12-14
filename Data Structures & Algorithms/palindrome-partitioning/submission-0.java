/*
a itself is a palindrome

aa is a palindrome

So essentially you will need to have one list of strings which will have all letters divided into their own strings and then another list which will have aa and then b so what I acn understand that I actually don't understand anything. 



*/

class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> res = new ArrayList<>();
        dfs(s, 0, res, new ArrayList<>());
        return res;
    }

    private void dfs(String s, int start, List<List<String>> res, List<String> path) {
        if (start == s.length()) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < s.length(); i++) {
            String temp = s.substring(start, i + 1);
            if (!validPalindrome(0, temp.length() - 1, temp)) {
                continue;
            } else {
                path.add(temp);
                dfs(s, i + 1, res, path);
                path.remove(path.size() - 1);
            }
        }
    }

    private boolean validPalindrome(int left, int right, String s) {
        while (left <= right ) {
            char l = s.charAt(left);
            char r = s.charAt(right);

            if (l == r) {
                left++;
                right--;
                continue;
            } else {
                return false;
            }
        }
        return true;
    }
}
