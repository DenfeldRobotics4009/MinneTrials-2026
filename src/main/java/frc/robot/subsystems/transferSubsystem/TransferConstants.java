package frc.robot.subsystems.transferSubsystem;

public class TransferConstants {

  // TODO find these
  public static final int transferMotorID = 5;
  public static final int gearboxServoID = 9;

  public enum FlipperPosition {
    // TODO tune these
    FlipUp(0),
    FlipDown(1);
    public final double flipperPosition;

    FlipperPosition(double flipperPosition) {
      this.flipperPosition = flipperPosition;
    }
  }

  public static final double flipperPidP = 1;
  public static final double flipperPidI = 1;
  public static final double flipperPidD = 1;
}
