package frc.robot.subsystems.manipulatorSubsystem;

public class ManipulatorConstants {
  // TODO tune these values to the correct heights of where the encoder says
  // creates the different locations for the arm
  public enum ArmPositions {
    ARMDOWN(0, 0),
    ARMLOW(1, 1),
    ARMMEDIUM(2, 2),
    ARMHIGH(3, 3);

    public final double pivotPosition;
    public final double linearActuatorPosition;

    ArmPositions(double pivotPosition, double linearActuatorPosition) {
      this.pivotPosition = pivotPosition;
      this.linearActuatorPosition = linearActuatorPosition;
    }
  }

  // TODO get id for these
  public static final int pivotMotorID = 6;
  public static final int linearActuatorMotorID = 7;
  public static final int manipulatorMotorID = 8;

  // TODO tune to slime out owen
  public static final double manipulatorMotorSpeed = 0.4009;

  // TODO TUNE THESE
  public static final double actuatorPidP = 1;
  public static final double actuatorPidI = 1;
  public static final double actuatorPidD = 1;
  public static final double pivotPidP = 1;
  public static final double pivotPidI = 1;
  public static final double pivotPidD = 1;
  public static final double pivotFeedForwardKCos = 1;
  public static final double pivotFeedForwardKCosRatio = 1;

  // TODO TUNE THIS
  public static final double correctPivotPosPadding = 1;
}
