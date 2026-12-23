package directory;

public class TelephoneNumber implements Comparable<TelephoneNumber> {

    private final int countryCode;
    private final String localNumber;

    public TelephoneNumber(int countryCode, String localNumber) {
        this.countryCode = countryCode;
        this.localNumber = localNumber;
    }

    public int getCountryCode() {
        return countryCode;
    }

    public String getLocalNumber() {
        return localNumber;
    }

    @Override
    public int compareTo(TelephoneNumber other) {
        int result = Integer.compare(countryCode, other.getCountryCode());
        if (result != 0) {
            return result;
        }
        return localNumber.compareTo(other.getLocalNumber());
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof TelephoneNumber)) {
            return false;
        }
        return compareTo((TelephoneNumber) object) == 0;
    }

    @Override
    public int hashCode() {
        return toString().hashCode();
    }

    @Override
    public String toString() {
        return "+" + countryCode + " " + localNumber;
    }
}
