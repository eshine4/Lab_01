/**
 * Product data class
 */
public class Product {
    private String name;
    private String description;
    private final String ID;
    private double cost;

    public Product(String name, String description, String ID, double cost) {
        if (ID == null || ID.trim().isEmpty()) throw new IllegalArgumentException("ID required");
        this.ID = ID.trim();
        this.name = name == null ? "" : name.trim();
        this.description = description == null ? "" : description.trim();
        setCost(cost);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name == null ? "" : name.trim(); }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description == null ? "" : description.trim(); }

    public String getID() { return ID; }

    public double getCost() { return cost; }
    public void setCost(double cost) {
        if (cost < 0) throw new IllegalArgumentException("Cost cannot be negative");
        this.cost = cost;
    }

    public String toCSV() {
        return String.join(", ", escapeCSV(ID), escapeCSV(name), escapeCSV(description), String.valueOf(cost));
    }

    public String toJSON() {
        return String.format("{\"ID\":\"%s\",\"name\":\"%s\",\"description\":\"%s\",\"cost\":%s}", jsonEscape(ID), jsonEscape(name), jsonEscape(description), cost);
    }

    public String toXML() {
        return String.format("<Product><ID>%s</ID><Name>%s</Name><Description>%s</Description><Cost>%s</Cost></Product>", xmlEscape(ID), xmlEscape(name), xmlEscape(description), String.valueOf(cost));
    }

    private String escapeCSV(String s) { if (s == null) return ""; if (s.contains(",") || s.contains("\"")) return "\"" + s.replace("\"","\"\"") + "\""; return s; }
    private String jsonEscape(String s) { return s == null ? "" : s.replace("\\","\\\\").replace("\"","\\\""); }
    private String xmlEscape(String s) { return s == null ? "" : s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;"); }

    @Override
    public String toString() { return name + " (" + ID + ") $" + cost; }
}
