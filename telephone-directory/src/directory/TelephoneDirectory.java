package directory;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import exceptions.*;

public class TelephoneDirectory {

    private final TreeMap<TelephoneNumber, TelephoneEntry> entries = new TreeMap<>();

    public void add(TelephoneEntry entry) throws DuplicateNumberException {
        TelephoneNumber number = entry.getNumber();
        if (entries.containsKey(number)) {
            throw new DuplicateNumberException("The number " + number + " is already in the directory.");
        }
        entries.put(number, entry);
    }

    public Iterator<Map.Entry<TelephoneNumber, TelephoneEntry>> iterator() {
        return entries.entrySet().iterator();
    }
}
