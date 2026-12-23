package directory;

public class Person extends TelephoneEntry {

    private final String firstName;
    private final String lastName;

    public Person(String firstName, String lastName, Address address, TelephoneNumber number) {
        super(address, number);
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    @Override
    public String description() {
        return "Person: " + firstName + " " + lastName + ", " + getAddress();
    }
}
