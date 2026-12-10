package frc.robot.subsystems.manipulatorSubsystem;

public class ManipulatorConstants {
  // TODO tune these values to the correct heights of where the encoder says
  // creates the different locations for the arm
  public enum ArmPositions {
    ARMDOWN(-1.02, 8),
    ARMLOW(-.3, 8),
    ARMMEDIUM(0, 8),
    ARMHIGH(.3, 8);
    public final double pivotPosition;
    public final double linearActuatorPosition;

    ArmPositions(double pivotPosition, double linearActuatorPosition) {
      this.pivotPosition = pivotPosition;
      this.linearActuatorPosition = linearActuatorPosition;
    }
  }
  // 0.0078 p for pivot
  // TODO get id for these
  public static final int pivotMotorID = 5;
  public static final int linearActuatorMotorID = 8;
  public static final int manipulatorMotorID = 4;

  // TODO tune to slime out owen
  public static final double manipulatorMotorSpeed = 0.4009;

  // TODO TUNE THESE
  public static final double actuatorPidP = 0.32;
  public static final double actuatorPidI = 0.001;
  public static final double actuatorPidD = 0.064;
  public static final double actuatorMaxVelocity = 720;
  public static final double actuatorMaxAcceleration = 1440;

  public static final double pivotPidP = 0.04;
  public static final double pivotPidI = 0;
  public static final double pivotPidD = 0.00;
  public static final double pivotMaxVelocity = 360;
  public static final double pivotMaxAcceleration = 360;

  public static final double pivotFeedForwardKS = 0.15;
  public static final double pivotFeedForwardKCos = 0.4;
  public static final double pivotFeedForwardKCosRatio = 0.25;

  // TODO TUNE THIS
  public static final double correctPivotPosPadding = 1;
}
