package flag;

public enum FlagColor {

    RED("Красный"),
    WHITE("Белый"),
    BLUE("Синий"),
    GREEN("Зелёный"),
    YELLOW("Жёлтый");

    private final String title;

    FlagColor(String title) {
        this.title = title;
    }

    public String title() {
        return title;
    }
}
