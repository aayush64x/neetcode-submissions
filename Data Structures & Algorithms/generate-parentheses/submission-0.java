class Solution {
    List<String> list = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        dfs("", 0, 0, n);
        return list;
    }

    public void dfs(String s, int open, int close, int n) {
        // done?
        if (s.length() == n * 2) {
            list.add(s);
            return;
        }

        // choice 1: add "("
        if (open < n) {
            dfs(s + "(", open + 1, close, n);
        }

        // choice 2: add ")"
        if ( close < open) {
            dfs(s + ")", open, close + 1, n);
        }
    }
}