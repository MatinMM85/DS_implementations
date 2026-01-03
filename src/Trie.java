public class Trie {
    private TrieNode root;
    public Trie() {
        root = new TrieNode('\0' , null);
    }

    public void insert(String word) {
        TrieNode current = root;

        for(char c : word.toCharArray()) {
            if(current.children[c-'a'] == null) {
                current.children[c-'a'] = new TrieNode(c, current);
            }
            current = current.children[c-'a'];
        }

        if(current.isWord) return;
        current.isWord = true;

        while (current != null){
            current.count++;
            current = current.parent;
        }

    }

    public boolean search(String word) {
        TrieNode current = root;
        for(char c : word.toCharArray()) {
            if(current.children[c-'a'] == null) return false;
            current = current.children[c-'a'];
        }
        return current.isWord;
    }

    public void delete(String word){
        TrieNode current = root;

        for(char c : word.toCharArray()) {
            if(current.children[c-'a'] == null) return;
            current = current.children[c-'a'];
        }
        if(! (current.isWord) ) return;
        current.isWord = false;

        while(current != root) {
            current.count--;
            if(current.count == 0) {
                current.parent.children[current.ch - 'a'] = null;
            }
            current = current.parent;
        }

    }




}
