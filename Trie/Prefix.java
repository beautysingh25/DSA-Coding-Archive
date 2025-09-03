/*      Prefix Problem
 * Find shortest unique prefix for every word in a given list.
 * Assume no word is prefix of another.
 * 
 * arr[] = {"zebra", "dog", "duck", "dove"}
 * ans = {"z", "dog", "du", "dov"}
 */

public class Prefix {
    static class Node{
        Node[] children = new Node[26];
        boolean eow = false;
        int freq;

        Node() {
            for(int i = 0; i < 26; i++) {
                children[i] = null;
            }
            freq = 0;
        }
    }

    public static Node root = new Node();

    public static void insert(String word) { //O(L)
        Node curr = root;
        for(int level = 0; level < word.length(); level++) {
            int idx = word.charAt(level) - 'a'; 
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            curr.children[idx].freq++;
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public static String findPrefix(String word) {
        Node curr = root;
        StringBuilder prefix = new StringBuilder();
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            prefix.append(word.charAt(i));
            curr = curr.children[idx];
            if (curr.freq == 1) {
                break; // unique prefix found
            }
        }
        return prefix.toString();
    }
    public static void main(String[] args) {
        String[] arr = {"zebra", "dog", "duck", "dove"};

        // Step 1: Build Trie
        for (String word : arr) {
            insert(word);
        }

        // Step 2: Get shortest unique prefixes
        for (String word : arr) {
            System.out.println(word + " -> " + findPrefix(word));
        }
    }
}
