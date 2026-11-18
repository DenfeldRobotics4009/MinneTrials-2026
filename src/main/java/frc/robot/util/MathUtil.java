package frc.robot.util;

public class MathUtil {
    public double roundToNearestIncrement(double number, double increment) {
        return increment * Math.round(number/increment);
    }
}
