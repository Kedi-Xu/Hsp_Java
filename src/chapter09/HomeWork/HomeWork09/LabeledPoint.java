package chapter09.HomeWork.HomeWork09;

public class LabeledPoint extends Point {
    private String label;

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        label = label;
    }

    public LabeledPoint(String label,double x, double y) {
        super(x, y);
        label = label;
    }
}
