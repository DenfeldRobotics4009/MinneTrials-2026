package frc.robot.subsystems.transferSubsystem;

public class TransferConstants {

  // TODO find these
  public static final int transferMotorID = 9;
  public static final int gearboxServoID = 0;

  public enum FlipperPosition {
    // TODO tune these
    FlipUp(0.246),
    FlipDown(0);
    public final double flipperPosition;

    FlipperPosition(double flipperPosition) {
      this.flipperPosition = flipperPosition;
    }
  }

  public enum IntakeState {
    STOP,
    INTAKE,
    OUTAKE,
    DOWN,
    UP;
  }

  public static final double flipperPidP = 1;
  public static final double flipperPidI = 1;
  public static final double flipperPidD = 1;

  // TODO tune these
  public static final double intakeSpeed = 1;
  public static final double flipperDownLow = 0;
  public static final double flipperDownHigh = 1;
  public static final double servoSpeedForeward = 0.8;
  public static final double servoSpeedBackward = 0.2;
}
