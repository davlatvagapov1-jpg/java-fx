package swapper;

public class WordSwapper {

    public static final String FORWARD = "→";
    public static final String BACKWARD = "←";

    private String left = "";
    private String right = "";
    private boolean forward = true;

    public void swap() {
        if (forward) {
            right = left;
            left = "";
        } else {
            left = right;
            right = "";
        }
        forward = !forward;
    }

    public String arrow() {
        return forward ? FORWARD : BACKWARD;
    }

    public String getLeft() {
        return left;
    }

    public void setLeft(String left) {
        this.left = left == null ? "" : left;
    }

    public String getRight() {
        return right;
    }

    public void setRight(String right) {
        this.right = right == null ? "" : right;
    }
}
