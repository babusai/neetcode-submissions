class PrefixTree {
    class TrieNode {
        char character;
        TrieNode[] children;
        boolean endOfAWord;
    }

    TrieNode root;

    public PrefixTree() {
        root = new TrieNode();
        root.children = new TrieNode[26];
    }

    public void insert(String word) {
        TrieNode current = root;
        TrieNode node;
        char character;
        for (int index = 0; index < word.length(); index++) {
            character = word.charAt(index);
            node = current.children[character - 'a'];
            if (node == null) {
                node = new TrieNode();
                node.character = character;
                node.children = new TrieNode[26];
                current.children[character - 'a'] = node;
            }
            current = node;
        }
        current.endOfAWord = true;
    }

    public boolean search(String word) {
        TrieNode current = root;
        TrieNode node;
        char character;
        for (int index = 0; index < word.length(); index++) {
            character = word.charAt(index);
            node = current.children[character - 'a'];
            if (node == null) {
                return false;
            }
            current = node;
        }
        return current.endOfAWord;
    }

    public boolean startsWith(String prefix) {
        TrieNode current = root;
        TrieNode node;
        char character;
        for (int index = 0; index < prefix.length(); index++) {
            character = prefix.charAt(index);
            node = current.children[character - 'a'];
            if (node == null) {
                return false;
            }
            current = node;
        }
        return true;
    }
}
