
class Solution {

    TrieNode root = new TrieNode();

    public List<String> findWords(char[][] board, String[] words) {
        List<String> result = new ArrayList<>();

        // 1. Build the Trie
        for (String word : words) {
            addWord(word);
        }

        // 2. Start DFS from every board cell
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                dfs(board, r, c, root, result);
            }
        }

        return result;
    }

    public void addWord(String word) {
        TrieNode cur = root;

        for (char c : word.toCharArray()) {
            if (!cur.children.containsKey(c)) {
                cur.children.put(c, new TrieNode());
            }

            cur = cur.children.get(c);
        }

        cur.word = word;
    }

    public void dfs(char[][] board, int r, int c,
                    TrieNode node, List<String> result) {

        // 1. Boundary and visited checks
        if (r < 0 || c < 0 || r >= board.length ||
            c >= board[0].length || board[r][c] == '#') {
            return;
        }

        // 2. Find matching character in Trie
        char character = board[r][c];
        TrieNode next = node.children.get(character);

        // 3. No matching prefix
        if (next == null) {
            return;
        }

        // 4. Check if complete word exists
        if (next.word != null) {
            result.add(next.word);
            next.word = null;
        }

        // 5. Mark current cell as visited
        board[r][c] = '#';

        // 6. Explore four directions
        dfs(board, r + 1, c, next, result);
        dfs(board, r - 1, c, next, result);
        dfs(board, r, c + 1, next, result);
        dfs(board, r, c - 1, next, result);

        // 7. Restore original character
        board[r][c] = character;
    }
}

class TrieNode {
    HashMap<Character, TrieNode> children = new HashMap<>();
    String word = null;
}
