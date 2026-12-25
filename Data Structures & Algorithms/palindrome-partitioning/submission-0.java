class Solution {

    List<List<String>> result = new ArrayList<>();

    public List<List<String>> partition(String s) {

        List<String> list = new ArrayList<>();

        dfs(s, list, 0);

        return result;
    }

    public void dfs(String s, List<String> list, int index) {

        if (index >= s.length()) {
            result.add(new ArrayList<>(list));
            return;
        }

        for (int i = index; i < s.length(); i++) {

            if (isPalindrome(s, index, i)) {

                list.add(s.substring(index, i + 1));

                dfs(s, list, i + 1);

                list.remove(list.size() - 1);
            }
        }
    }

    public boolean isPalindrome(String s, int left, int right) {

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}