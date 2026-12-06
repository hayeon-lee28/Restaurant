package restaurant.dto;

public enum OrderType {
    STORE("매장"),
    DELIVERY("배달");

    private final String label;

    private OrderType(String label) { this.label = label ; }

    public String getLabel() { return label ; }

}
