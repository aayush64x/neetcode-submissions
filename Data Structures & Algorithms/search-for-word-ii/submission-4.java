class Solution {
    TrieNode root = new TrieNode();
    public List<String> findWords(char[][] board, String[] words) {
        List<String> list = new ArrayList<>(); 

        for(String word : words){
            addWord(word); 
        }
        for(int r = 0; r < board.length; r++){
            for(int c = 0; c < board[0].length; c++){
                dfs(board, r, c, root, list);
            }
        }
        return list; 
    }

    public void dfs(char[][] board, int r, int c, TrieNode node, List<String> list){
        if(r < 0 || c < 0 || r >= board.length || 
        c >= board[0].length || board[r][c] == '#'){
            return; 
        }

        char letter = board[r][c]; 
        TrieNode next = node.children.get(letter); 
        
        if(next == null){
            return; 
        }

        if(next.word != null){
            list.add(next.word); 
            next.word = null; 
        }
        board[r][c] = '#';
        dfs(board, r+1, c , next, list);
        dfs(board, r-1, c, next, list); 
        dfs(board, r, c+1, next, list); 
        dfs(board, r, c-1, next, list); 

        board[r][c] = letter; 

    }

    public void addWord(String word){
        TrieNode cur = root; 
        for( char c : word.toCharArray()){
            if(!cur.children.containsKey(c)){
                cur.children.put(c, new TrieNode()); 
            }
            cur = cur.children.get(c);
        }
        cur.word = word; 
    }
}

class TrieNode{
    HashMap<Character, TrieNode> children = new HashMap<>(); 
    String word = null; 
}
