public class Bottle {
    private double size;
    private double comparison;

    public Bottle(double maximum) {
        size = maximum;
    }

    public double updateAmount(double removed) {
        comparison = size;
        if (removed > 0 && removed <= size) {
            size -= removed;
            if (size < (comparison * .25)) {
                size = comparison;
            }
        }
        return size;
    }

        public double gimmeSize() {
        return size;
    }
}