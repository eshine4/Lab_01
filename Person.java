import java.util.Calendar;

public class Person {

    private String firstName;
    private String lastName;
    private final String ID;
    private String title;
    private int YOB;

    /**
     * Construct a Person object.
     *
     * @param firstName first name
     * @param lastName  last name
     * @param ID        identifier (will be final / immutable)
     * @param title     prefix/title (Mr., Ms., Dr., etc.)
     * @param YOB       year of birth (must be between 1940 and 2010)
     * @throws IllegalArgumentException if YOB is out of range or ID is null/empty
     */
    public Person(String firstName, String lastName, String ID, String title, int YOB) {
        if (ID == null || ID.trim().isEmpty()) {
            throw new IllegalArgumentException("ID must not be empty.");
        }
        this.ID = ID.trim();
        this.firstName = firstName == null ? "" : firstName.trim();
        this.lastName = lastName == null ? "" : lastName.trim();
        this.title = title == null ? "" : title.trim();
        setYOB(YOB); // validates range
    }

    /**
     * @return the firstName
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Set the first name.
     *
     * @param firstName the first name to set
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName == null ? "" : firstName.trim();
    }

    /**
     * @return the lastName
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Set the last name.
     *
     * @param lastName the last name to set
     */
    public void setLastName(String lastName) {
        this.lastName = lastName == null ? "" : lastName.trim();
    }

    /**
     * @return the ID (immutable)
     */
    public String getID() {
        return ID;
    }

    /**
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Set the title/prefix for the person.
     *
     * @param title title to set (e.g. Mr., Ms., Dr.)
     */
    public void setTitle(String title) {
        this.title = title == null ? "" : title.trim();
    }

    /**
     * @return the YOB (year of birth)
     */
    public int getYOB() {
        return YOB;
    }

    /**
     * Set the year of birth. Must be between 1940 and 2010 inclusive.
     *
     * @param YOB year of birth to set
     * @throws IllegalArgumentException if YOB outside 1940-2010
     */
    public void setYOB(int YOB) {
        if (YOB < 1940 || YOB > 2010) {
            throw new IllegalArgumentException("YOB must be between 1940 and 2010.");
        }
        this.YOB = YOB;
    }

    // --- Required additional methods ---

    /**
     * Returns the full name in the form "firstName lastName".
     *
     * @return the full name
     */
    public String fullName() {
        return (firstName + " " + lastName).trim();
    }

    /**
     * Returns the formal name in the form "title fullName".
     * If title is empty, returns fullName().
     *
     * @return the formal name
     */
    public String formalName() {
        if (title == null || title.isBlank()) {
            return fullName();
        }
        return (title + " " + fullName()).trim();
    }

    /**
     * Returns the current age (as a String) using the system current year.
     *
     * @return the age as a String
     */
    public String getAge() {
        int year = Calendar.getInstance().get(Calendar.YEAR);
        return getAge(year);
    }

    /**
     * Returns the age (as a String) for a specified year using the person's YOB.
     *
     * @param year the year to calculate age for (e.g. 2025)
     * @return the age as a String
     */
    public String getAge(int year) {
        int age = year - this.YOB;
        return String.valueOf(age);
    }

    /**
     * Returns a CSV representation suitable for file output.
     * Format: id, firstName, lastName, title, YOB
     *
     * @return a CSV string
     */
    public String toCSV() {
        return String.join(", ", escapeCSV(ID), escapeCSV(firstName), escapeCSV(lastName), escapeCSV(title), String.valueOf(YOB));
    }

    /**
     * Returns a JSON representation (simple, single-line).
     *
     * @return a JSON string
     */
    public String toJSON() {
        return String.format(
                "{\"ID\":\"%s\",\"firstName\":\"%s\",\"lastName\":\"%s\",\"title\":\"%s\",\"YOB\":%d}",
                jsonEscape(ID), jsonEscape(firstName), jsonEscape(lastName), jsonEscape(title), YOB
        );
    }

    /**
     * Returns a simple XML representation.
     *
     * @return an XML string
     */
    public String toXML() {
        return String.format(
                "<Person><ID>%s</ID><FirstName>%s</FirstName><LastName>%s</LastName><Title>%s</Title><YOB>%d</YOB></Person>",
                xmlEscape(ID), xmlEscape(firstName), xmlEscape(lastName), xmlEscape(title), YOB
        );
    }

    @Override
    public String toString() {
        return formalName() + " (" + ID + ")";
    }

    // --- lightweight escaping helpers ---

    private String escapeCSV(String s) {
        if (s == null) return "";
        if (s.contains(",") || s.contains("\"") || s.contains("\n")) {
            return "\"" + s.replace("\"", "\"\"") + "\"";
        }
        return s;
    }

    private String jsonEscape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private String xmlEscape(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;");
    }
}
