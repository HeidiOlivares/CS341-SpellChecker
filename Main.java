public class Main {
    public static void main(String[] args) {
        Dictionary dictionary = new Dictionary();
        dictionary.load("The quick brown fox jumps over the lazy dog. "
                + "The dog sleeps while the fox runs.");

        System.out.println("Dictionary (" + dictionary.size() + " words):");
        for (String word : dictionary.getSortedWords()) {
            System.out.println("  " + word);
        }

        String sample = "The quik brown dog runs.";
        System.out.println("\nSpell checking: " + sample);
        for (String word : sample.split("\\s+")) {
            System.out.println("  " + word + " -> "
                    + (dictionary.spellCheck(word) ? "correct" : "MISSPELLED"));
        }
    }
}
