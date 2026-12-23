package directory;

import java.util.ArrayList;
import java.util.List;

public class SampleEntries {

    public List<TelephoneEntry> create() {
        List<TelephoneEntry> list = new ArrayList<>();
        addPeople(list);
        addCompanies(list);
        return list;
    }

    private void addPeople(List<TelephoneEntry> list) {
        list.add(new Person("Michal", "Wisniewski", new Address("Lodz", "Narutowicza", 34, "90-135"), new TelephoneNumber(48, "698410273")));
        list.add(new Person("Katarzyna", "Lewandowska", new Address("Gdansk", "Dluga", 17, "80-827"), new TelephoneNumber(48, "537220918")));
        list.add(new Person("Piotr", "Wojcik", new Address("Praha", "Vodickova", 9, "110 00"), new TelephoneNumber(420, "724551630")));
    }

    private void addCompanies(List<TelephoneEntry> list) {
        list.add(new Company("Piekarnia Zlote Klosy", new Address("Lodz", "Zgierska", 210, "91-495"), new TelephoneNumber(48, "426580341")));
        list.add(new Company("Serwis Rowerowy Szprycha", new Address("Lodz", "Rewolucji 1905 r.", 52, "90-213"), new TelephoneNumber(48, "426397705")));
        list.add(new Company("Wojcik Transport", new Address("Praha", "Vodickova", 9, "110 00"), new TelephoneNumber(420, "724551630")));
    }
}
