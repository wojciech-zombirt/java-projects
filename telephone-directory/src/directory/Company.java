package directory;

public class Company extends TelephoneEntry {

    private final String name;

    public Company(String name, Address address, TelephoneNumber number) {
        super(address, number);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String description() {
        return "Company: " + name + ", " + getAddress();
    }
}
