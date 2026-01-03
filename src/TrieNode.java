public class TrieNode {
    TrieNode[] children;
    TrieNode parent;
    int count;
    boolean isWord;
    char ch;

    public TrieNode(char ch , TrieNode parent) {
        children = new TrieNode[26];
        this.parent = parent;
        count = 0;
        isWord = false;
        this.ch = ch;
    }


}
