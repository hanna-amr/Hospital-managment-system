public class User {
    public String name;
    public String Username;
    public String password;
    public String phone;
    public String id;

    public User(String name, String Username, String password, String phone, String id) {
        this.name = name;
        this.Username = Username;
        this.password = password;
        this.phone = phone;
        this.id = id;
    }

    public User() {
    }

    public void setName(String name)         { this.name = name; }
    public void setUsername(String Username) { this.Username = Username; }
    public void setPassword(String password) { this.password = password; }
    public void setPhone(String phone)       { this.phone = phone; }
    public void setId(String id)             { this.id = id; }

    public String getName()     { return name; }
    public String getUsername() { return Username; }
    public String getPassword() { return password; }
    public String getPhone()    { return phone; }
    public String getId()       { return id; }

    public void Display() {
        System.out.println("Name: "  + name);
        System.out.println("Phone: " + phone);
        System.out.println("ID: "    + id);
    }
}