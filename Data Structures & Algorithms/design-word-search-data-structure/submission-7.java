class WordDictionary {
    TrieNode root; 

    public WordDictionary() {
        root = new TrieNode(); 
    }

    public void addWord(String word) {
        TrieNode cur = root; 
        for(char c : word.toCharArray()){
            if(!cur.children.containsKey(c)){
                cur.children.put(c, new TrieNode()); 
            }
            cur = cur.children.get(c); 
        }
        cur.isEnd = true; 
    }

    public boolean search(String word) {
        return dfs(word, 0, root);

    }
    public boolean dfs(String word, int index, TrieNode node){

        if (index == word.length()) {
            return node.isEnd;
        }
        char c = word.charAt(index);

        if( c == '.'){
            for(TrieNode children : node.children.values()){
                if( dfs(word, index + 1, children)){
                    return true; 
                }
            }
            return false; 
        }
        if(!node.children.containsKey(c)){
            return false; 
        }
        return dfs(word, index+1, node.children.get(c));

    }
}
class TrieNode{
    HashMap<Character, TrieNode> children = new HashMap<>(); 
    boolean isEnd = false; 
}
