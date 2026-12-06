package agh.po.lab5;



public class Positionxy {

    private double x;
    private double y;

    public Positionxy() {
        this(0, 0);
    }

    public Positionxy(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void move(double dt, double v, Positionxy target) {

        if (target == null) {
            throw new IllegalArgumentException("Target is bad choose some other destination");
        }

        if (!Double.isFinite(dt) || !Double.isFinite(v)
                || dt < 0 || v < 0) {

            throw new IllegalArgumentException(
                    "Time and velocity must be finite and nonnegative");
        }


        double dx = target.x - this.x;
        double dy = target.y - this.y;

        double distance = Math.sqrt(dx * dx + dy * dy);

        double step = v * dt;

        if (distance == 0) {
            return;
        }

        if (step >= distance) {
            this.x = target.x;
            this.y = target.y;
        } else {
            this.x += step * dx / distance;
            this.y += step * dy / distance;
        }
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}



