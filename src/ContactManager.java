import java.io.*;
import java.util.*;

public class ContactManager {
    private Trie trie = new Trie();
    private List<Contact> contactList = new ArrayList<>();
    private final String FILE_PATH = "contacts.txt";

    public ContactManager() {
        loadContacts(); // Load contacts from file at startup
    }

    public void addContact(String name, String phone) {
        Contact c = new Contact(name, phone);
        contactList.add(c);
        trie.insert(name.toLowerCase(), c);
        saveContacts(); // Save every time we add
    }

    public List<Contact> search(String prefix) {
        return trie.search(prefix.toLowerCase());
    }

    public List<Contact> getAllContacts() {
        return new ArrayList<>(contactList);
    }

    public void deleteContact(Contact c) {
        contactList.remove(c);
        trie = new Trie(); // Reset and rebuild trie
        for (Contact con : contactList) trie.insert(con.name.toLowerCase(), con);
        saveContacts(); // Save after deletion
    }

    public void editContact(Contact oldContact, String newName, String newPhone) {
        deleteContact(oldContact);
        addContact(newName, newPhone);
    }

    private void saveContacts() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (Contact c : contactList) {
                writer.write(c.name + "," + c.phone);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadContacts() {
        File file = new File(FILE_PATH);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    addContact(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
