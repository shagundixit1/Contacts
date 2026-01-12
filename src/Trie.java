import java.util.*;

public class Trie {
    private class TrieNode {
        Map<Character, TrieNode> children = new HashMap<>();
        List<Contact> contacts = new ArrayList<>();
    }

    private TrieNode root = new TrieNode();

    public void insert(String name, Contact contact) {
        TrieNode node = root;
        for (char c : name.toCharArray()) {
            node = node.children.computeIfAbsent(c, k -> new TrieNode());
        }
        node.contacts.add(contact); // Add contact at end of prefix
    }

    public List<Contact> search(String prefix) {
        TrieNode node = root;
        for (char c : prefix.toCharArray()) {
            if (!node.children.containsKey(c)) {
                return new ArrayList<>();
            }
            node = node.children.get(c);
        }
        return collectContacts(node);
    }

    private List<Contact> collectContacts(TrieNode node) {
        List<Contact> result = new ArrayList<>(node.contacts);
        for (TrieNode child : node.children.values()) {
            result.addAll(collectContacts(child));
        }
        return result;
    }
}
