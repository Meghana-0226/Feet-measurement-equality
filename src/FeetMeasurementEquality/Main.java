package FeetMeasurementEquality;
class  FeetMeasurementEquality {
    enum LengthUnit {
        FEET(1.0),
        INCHES(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(0.0328084);
        private final double toFeet;
        LengthUnit(double toFeet) {
            this.toFeet = toFeet;
        }
        double toFeet(double value) {
            return value * toFeet;
        }
        double fromFeet(double feetValue) {
            return feetValue / toFeet;
        }
    }
    static class QuantityLength {
        private final double value;
        private final LengthUnit unit;
        QuantityLength(double value, LengthUnit unit) {
            if (unit == null || !Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid input");
            }
            this.value = value;
            this.unit = unit;
        }
        private double toFeet() {
            return unit.toFeet(value);
        }
        QuantityLength add(QuantityLength other) {
            if (other == null) {
                throw new IllegalArgumentException("Null value not allowed");
            }
            double sumFeet = this.toFeet() + other.toFeet();
            double resultValue = unit.fromFeet(sumFeet);
            return new QuantityLength(resultValue, this.unit);
        }
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            QuantityLength other = (QuantityLength) obj;
            return Double.compare(this.toFeet(), other.toFeet()) == 0;
        }
        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit + ")";
        }
    }
    public static void main(String[] args) {
        System.out.println(
                new QuantityLength(1.0, LengthUnit.FEET)
                        .add(new QuantityLength(2.0, LengthUnit.FEET))
        );
        System.out.println(
                new QuantityLength(1.0, LengthUnit.FEET)
                        .add(new QuantityLength(12.0, LengthUnit.INCHES))
        );
        System.out.println(
                new QuantityLength(12.0, LengthUnit.INCHES)
                        .add(new QuantityLength(1.0, LengthUnit.FEET))
        );
        System.out.println(
                new QuantityLength(1.0, LengthUnit.YARDS)
                        .add(new QuantityLength(3.0, LengthUnit.FEET))
        );
        System.out.println(
                new QuantityLength(2.54, LengthUnit.CENTIMETERS)
                        .add(new QuantityLength(1.0, LengthUnit.INCHES))
        );
        System.out.println(
                new QuantityLength(5.0, LengthUnit.FEET)
                        .add(new QuantityLength(0.0, LengthUnit.INCHES))
        );
        System.out.println(
                new QuantityLength(5.0, LengthUnit.FEET)
                        .add(new QuantityLength(-2.0, LengthUnit.FEET))
        );
    }
}