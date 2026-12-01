class WordDictionary {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean endOfAWord;
    }

    TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode current = root;
        TrieNode node;
        char character;
        for (int index = 0; index < word.length(); index++) {
            character = word.charAt(index);
            node = current.children[character - 'a'];
            if (node == null) {
                node = new TrieNode();
                current.children[character - 'a'] = node;
            }
            current = node;
        }
        current.endOfAWord = true;
    }

    public boolean search(String word) {
        return search(word, root);
    }

    private boolean search(String word, TrieNode current) {
        TrieNode node;
        char character;
        String suffix;
        for (int index = 0; index < word.length(); index++) {
            character = word.charAt(index);
            if (character != '.') {
                node = current.children[character - 'a'];
                if (node == null) {
                    return false;
                }
                current = node;
            } else {
                suffix = word.substring(index + 1);
                for (TrieNode child : current.children) {
                    if (child != null && search(suffix, child)) {
                        return true;
                    }
                }
                return false;
            }
        }
        return current.endOfAWord;
    }
}
