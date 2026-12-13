package frc.robot.subsystems.transferSubsystem;

public class TransferConstants {

  // TODO find these
  public static final int intakeMotorID = 9;
  public static final int flipperMotorID = 11;
  // public static final int gearboxServoID = 0;

  public enum FlipperPosition {
    // TODO tune these
    FlipUp(0.23),
    FlipDown(0.05);
    public final double flipperPosition;

    FlipperPosition(double flipperPosition) {
      this.flipperPosition = flipperPosition;
    }
  }

  public static final double flipperPidP = 1;
  public static final double flipperPidI = 1;
  public static final double flipperPidD = 1;
  // TODO tune
  public static final double flipperMaxVelocity = 0.0;
  public static final double flipperMaxAcceleration = 0.0;

  // TODO tune these
  public static final double intakeSpeed = 1;
  public static final double flipperDownLow = 0;
  public static final double flipperDownHigh = 1;
  // public static final double servoPositionForward = 0.8;
  // public static final double servoPositionBackward = 0.2;
}
