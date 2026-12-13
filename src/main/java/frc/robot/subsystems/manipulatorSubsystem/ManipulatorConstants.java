// package frc.robot.subsystems.manipulatorSubsystem;

// public class ManipulatorConstants {
//   // TODO tune these values to the correct heights of where the encoder says
//   // creates the different locations for the arm
//   // LINEAR ACTUATOR 0 is 1&3/4 in. from wood plate to black part of arm
//   public enum ArmPositions {
//     ARMDOWNRETRACTED(-8.8, -0.35),
//     ARMDOWN(-8.8, 6.5),
//     ARMLOW(-0.3, 1),
//     ARMMEDIUM(2.95, 0),
//     ARMHIGH(5.04, 6.5);
//     public final double pivotPosition;
//     public final double linearActuatorPosition;

//     ArmPositions(double pivotPosition, double linearActuatorPosition) {
//       this.pivotPosition = pivotPosition;
//       this.linearActuatorPosition = linearActuatorPosition;
//     }
//   }
//   // 0.0078 p for pivot
//   // TODO get id for these
//   public static final int pivotMotorID = 5;
//   public static final int linearActuatorMotorID = 8;
//   public static final int manipulatorMotorID = 4;

//   public static final double limitSwitchZero = -9.15;

//   // TODO tune to slime out owen
//   public static final double manipulatorMotorSpeed = 0.4009;

//   public static final double actuatorPidP = 0.5;
//   public static final double actuatorPidI = 0.0;
//   public static final double actuatorPidD = 50;
//   public static final double actuatorMaxVelocity = 500;
//   public static final double actuatorMaxAcceleration = 1000;

//   public static final double pivotPidP = 0.75;
//   public static final double pivotPidI = 0;
//   public static final double pivotPidD = 0.08;
//   public static final double pivotMaxVelocity = 400;
//   public static final double pivotMaxAcceleration = 800;

//   public static final double pivotFeedForwardKS = 0.15;
//   public static final double pivotFeedForwardKCos = 0.25;
//   public static final double pivotFeedForwardKCosRatio = 0.027777;
//   public static final double allowedClosedLoopEror = 0.1;

//   // TODO TUNE THIS
//   public static final double correctPivotPosPadding = 0.1;
//   public static final double actuatorRetractedTolerance = 0.1;
// }
