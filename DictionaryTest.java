import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DictionaryTest {

    private Dictionary dictionary;

    /*      mango
     *     /     \
     *  cherry   peach
     *  /   \        \
     * apple fig     plum
     */
    @BeforeEach
    void setUp() {
        dictionary = new Dictionary();
        for (String w : new String[] {"mango", "cherry", "peach", "apple", "fig", "plum"}) {
            assertTrue(dictionary.insertWordNode(w));
            assertTrue(dictionary.isValidBST());
        }
    }

    @Test
    void insertIntoEmptyTreeSetsRoot() {
        Dictionary empty = new Dictionary();
        assertTrue(empty.insertWordNode("hello"));
        assertEquals("hello", empty.root.word);
        assertNull(empty.root.left);
        assertNull(empty.root.right);
        assertTrue(empty.isValidBST());
    }

    @Test
    void insertAssignsCorrectPointers() {
        assertEquals("mango", dictionary.root.word);
        assertEquals("cherry", dictionary.root.left.word);
        assertEquals("peach", dictionary.root.right.word);
        assertEquals("apple", dictionary.root.left.left.word);
        assertEquals("fig", dictionary.root.left.right.word);
        assertEquals("plum", dictionary.root.right.right.word);
        assertNull(dictionary.root.right.left);
    }

    @Test
    void insertRejectsDuplicatesAndBlanks() {
        assertFalse(dictionary.insertWordNode("fig"));
        assertFalse(dictionary.insertWordNode("FIG!"));
        assertFalse(dictionary.insertWordNode("..."));
        assertFalse(dictionary.insertWordNode(null));
        assertEquals(6, dictionary.size());
        assertTrue(dictionary.isValidBST());
    }

    @Test
    void removeMissingWord() {
        assertFalse(dictionary.checkWord("kiwi"));
        assertEquals(6, dictionary.size());
        assertTrue(dictionary.isValidBST());
    }

    @Test
    void removeLeaf() {
        assertTrue(dictionary.checkWord("apple"));
        assertNull(dictionary.root.left.left);
        assertFalse(dictionary.spellCheck("apple"));
        assertEquals(5, dictionary.size());
        assertTrue(dictionary.isValidBST());
    }

    @Test
    void removeNodeWithOneRightChild() {
        assertTrue(dictionary.checkWord("peach"));
        assertEquals("plum", dictionary.root.right.word);
        assertEquals(5, dictionary.size());
        assertTrue(dictionary.isValidBST());
    }

    @Test
    void removeNodeWithOneLeftChild() {
        assertTrue(dictionary.checkWord("fig"));
        assertTrue(dictionary.checkWord("cherry"));
        assertEquals("apple", dictionary.root.left.word);
        assertEquals(4, dictionary.size());
        assertTrue(dictionary.isValidBST());
    }

    @Test
    void removeNodeWithTwoChildren() {
        assertTrue(dictionary.checkWord("cherry"));
        assertEquals("fig", dictionary.root.left.word);
        assertEquals("apple", dictionary.root.left.left.word);
        assertNull(dictionary.root.left.right);
        assertTrue(dictionary.isValidBST());
    }

    @Test
    void removeRootWithTwoChildren() {
        assertTrue(dictionary.checkWord("mango"));
        assertEquals("peach", dictionary.root.word);
        assertEquals(List.of("apple", "cherry", "fig", "peach", "plum"),
                dictionary.getSortedWords());
        assertTrue(dictionary.isValidBST());
    }

    @Test
    void removeEveryWord() {
        for (String w : dictionary.getSortedWords()) {
            assertTrue(dictionary.checkWord(w));
            assertTrue(dictionary.isValidBST());
        }
        assertNull(dictionary.root);
        assertEquals(0, dictionary.size());
    }

    @Test
    void wordsAreSorted() {
        assertEquals(List.of("apple", "cherry", "fig", "mango", "peach", "plum"),
                dictionary.getSortedWords());
    }

    @Test
    void spellCheckSampleString() {
        Dictionary d = new Dictionary();
        d.load("The cat sat on the mat.");
        assertTrue(d.isValidBST());
        for (String w : "The cat sat.".split(" ")) {
            assertTrue(d.spellCheck(w), w);
        }
        assertFalse(d.spellCheck("catt"));
        assertFalse(new Dictionary().spellCheck("cat"));
    }

    @Test
    void validatorCatchesWrongOrder() {
        dictionary.root.left.right.word = "zebra"; // bigger than root, on the left side
        assertFalse(dictionary.isValidBST());
    }

    @Test
    void validatorCatchesCycle() {
        dictionary.root.left.left.left = dictionary.root;
        assertFalse(dictionary.isValidBST());
    }
}
