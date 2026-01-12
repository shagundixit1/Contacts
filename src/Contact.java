public class Contact {
    String name;
    String phone;

    public Contact(String name, String phone) {
        this.name = name.toLowerCase();
        this.phone = phone;
    }

    public String toString() {
        return name + " : " + phone;
    }
}
