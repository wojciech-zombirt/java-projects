package directory;

public abstract class TelephoneEntry {

    private final Address address;
    private final TelephoneNumber number;

    public TelephoneEntry(Address address, TelephoneNumber number) {
        this.address = address;
        this.number = number;
    }

    public Address getAddress() {
        return address;
    }

    public TelephoneNumber getNumber() {
        return number;
    }

    public abstract String description();
}
