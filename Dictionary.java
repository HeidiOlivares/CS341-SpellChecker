import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/** A spell-checking dictionary stored in a hand-written Binary Search Tree. */
public class Dictionary {

    /** One tree node. Package-private so the tests can inspect the pointers. */
    static class Node {
        String word;
        Node left;   // words that come before this one
        Node right;  // words that come after this one

        Node(String word) {
            this.word = word;
        }
    }

    Node root;
    private int size;

    /** Lowercases a word and trims punctuation from both ends. */
    private static String normalize(String word) {
        if (word == null) {
            return "";
        }
        return word.toLowerCase().replaceAll("^[^a-z0-9]+|[^a-z0-9]+$", "");
    }

    /** Inserts every word of a paragraph. */
    public void load(String paragraph) {
        for (String word : paragraph.split("\\s+")) {
            insertWordNode(word);
        }
    }

    /** Adds a word as a new leaf. Returns false if it is blank or already there. */
    public boolean insertWordNode(String word) {
        String key = normalize(word);
        if (key.isEmpty()) {
            return false;
        }
        if (root == null) {
            root = new Node(key);
            size++;
            return true;
        }
        Node current = root;
        while (true) {
            int cmp = key.compareTo(current.word);
            if (cmp == 0) {
                return false; // no duplicates
            }
            Node next = (cmp < 0) ? current.left : current.right;
            if (next == null) {
                if (cmp < 0) {
                    current.left = new Node(key);
                } else {
                    current.right = new Node(key);
                }
                size++;
                return true;
            }
            current = next;
        }
    }

    /**
     * REMOVES a word from the tree (the assignment gives this name to deletion).
     * Returns true if the word was removed, false if it was not in the tree.
     */
    public boolean checkWord(String word) {
        String key = normalize(word);
        if (!spellCheck(key)) {
            return false; // case (a): not in the tree
        }
        root = remove(root, key);
        size--;
        return true;
    }

    /** Removes key from this subtree and returns the subtree's new root. */
    private Node remove(Node node, String key) {
        int cmp = key.compareTo(node.word);
        if (cmp < 0) {
            node.left = remove(node.left, key);
        } else if (cmp > 0) {
            node.right = remove(node.right, key);
        } else {
            // cases (b) and (c): no children or one child
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            // case (d): two children. Copy the next word in order, then delete it.
            Node successor = findMin(node.right);
            node.word = successor.word;
            node.right = remove(node.right, successor.word);
        }
        return node;
    }

    private Node findMin(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    /** Returns true if the word is in the dictionary. */
    public boolean spellCheck(String word) {
        String key = normalize(word);
        Node current = root;
        while (current != null) {
            int cmp = key.compareTo(current.word);
            if (cmp == 0) {
                return true;
            }
            current = (cmp < 0) ? current.left : current.right;
        }
        return false;
    }

    public int size() {
        return size;
    }

    /** All words in alphabetical order (in-order traversal). */
    public List<String> getSortedWords() {
        List<String> words = new ArrayList<>();
        inOrder(root, words);
        return words;
    }

    private void inOrder(Node node, List<String> words) {
        if (node == null) {
            return;
        }
        inOrder(node.left, words);
        words.add(node.word);
        inOrder(node.right, words);
    }

    /** True if there are no cycles or shared nodes, ordering holds, and size is right. */
    public boolean isValidBST() {
        Set<Node> visited = Collections.newSetFromMap(new IdentityHashMap<>());
        return isValid(root, null, null, visited) && visited.size() == size;
    }

    /** Every word in this subtree must be strictly between min and max. */
    private boolean isValid(Node node, String min, String max, Set<Node> visited) {
        if (node == null) {
            return true;
        }
        if (!visited.add(node)) {
            return false; // reached the same node twice
        }
        if (min != null && node.word.compareTo(min) <= 0) {
            return false;
        }
        if (max != null && node.word.compareTo(max) >= 0) {
            return false;
        }
        return isValid(node.left, min, node.word, visited)
                && isValid(node.right, node.word, max, visited);
    }
}
