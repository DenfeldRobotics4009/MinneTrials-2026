// package frc.robot.subsystems.manipulatorSubsystem;

// import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
// import edu.wpi.first.wpilibj2.command.Command;
// import edu.wpi.first.wpilibj2.command.Commands;
// import edu.wpi.first.wpilibj2.command.SubsystemBase;
// import frc.robot.subsystems.manipulatorSubsystem.ManipulatorConstants.ArmPositions;
// import frc.robot.subsystems.manipulatorSubsystem.ManipulatorIO.ManipulatorInputs;
// import frc.robot.subsystems.transferSubsystem.TransferConstants.FlipperPosition;
// import frc.robot.subsystems.transferSubsystem.TransferSubsystem;
// import org.littletonrobotics.junction.AutoLogOutput;

// public class ManipulatorSubsystem extends SubsystemBase {
//   private final ManipulatorIO io;
//   private final ManipulatorInputs inputs;
//   private ArmPositions armPositionDesired = ArmPositions.ARMDOWNRETRACTED;
//   public ArmPositions armPositionLast = ArmPositions.ARMDOWNRETRACTED;

//   public ManipulatorSubsystem(ManipulatorIO io) {
//     this.io = io;
//     this.inputs = new ManipulatorInputs();
//   }

//   @AutoLogOutput
//   public Command settarget(ArmPositions newArmPositions, TransferSubsystem transfer) {
//     return this.runOnce(
//         () -> {
//           if (newArmPositions != ArmPositions.ARMDOWN
//               && transfer.flipperPosition == FlipperPosition.FlipDown) {

//             armPositionDesired = newArmPositions;
//             return;
//           }
//           if (transfer.flipperPosition == FlipperPosition.FlipUp
//               && ((newArmPositions == ArmPositions.ARMDOWN
//                       || newArmPositions == ArmPositions.ARMDOWNRETRACTED)
//                   && (armPositionLast == ArmPositions.ARMDOWN
//                       || armPositionLast == ArmPositions.ARMDOWNRETRACTED))) {
//             armPositionDesired = newArmPositions;
//           }
//         });
//   }

//   public Command intakeManipulatorCommand() {
//     return Commands.startEnd(
//         () -> {
//           io.setManipulatorSpeed(ManipulatorConstants.manipulatorMotorSpeed);
//         },
//         () -> {
//           io.setManipulatorSpeed(0);
//         });
//   }

//   public Command outtakeManipulatorCommand() {
//     return Commands.startEnd(
//         () -> {
//           io.setManipulatorSpeed(-ManipulatorConstants.manipulatorMotorSpeed);
//         },
//         () -> {
//           io.setManipulatorSpeed(0);
//         });
//   }

//   public ArmPositions getArmPositionLast() {
//     return armPositionLast;
//   }

//   public boolean atDesiredPosition() {
//     return armPositionLast == armPositionDesired;
//   }

//   public void setManipulatorSpeed(double speed) {
//     io.setManipulatorSpeed(speed);
//   }

//   private void goToLastPivotPosition() {
//     io.updatePivotPidLoop(armPositionLast.pivotPosition);
//   }

//   private void goToDesiredLinearActuatorPos() {
//     io.updateActuatorPidLoop(armPositionDesired.linearActuatorPosition);
//   }

//   private void retractLinearActuator() {
//     io.updateActuatorPidLoop(0);
//   }

//   private void goToDesiredPivotPos() {
//     io.updatePivotPidLoop(armPositionDesired.pivotPosition);
//   }

//   @AutoLogOutput
//   @Override
//   public void periodic() {
//     io.updateInputs(inputs);
//     SmartDashboard.putNumber("Target Arm Position", armPositionDesired.pivotPosition);
//     SmartDashboard.putNumber("Pivot Encoder Value", inputs.pivotPosition);
//     SmartDashboard.putNumber("Linear Actuator Position", inputs.linearActuatorPosition);
//     if (!atDesiredPosition()) {
//       if (inputs.linearActuatorPosition < ManipulatorConstants.actuatorRetractedTolerance) {
//         // Happens when LA is fully retracted, pivot goes to location
//         goToDesiredPivotPos();
//         retractLinearActuator();
//         if (Math.abs(inputs.pivotPosition - armPositionDesired.pivotPosition)
//             < ManipulatorConstants.correctPivotPosPadding) {
//           // sets last arm position to the desired arm position when pivot gets close enough to
//           // correct location
//           armPositionLast = armPositionDesired;
//         }
//       } else {
//         // Retracts LA so it can move the pivot while holding pivot position
//         retractLinearActuator();
//         goToLastPivotPosition();
//       }
//     } else {
//       // when at desired position it extends/holds LA while holding pivot position
//       goToDesiredLinearActuatorPos();
//       goToLastPivotPosition();
//     }
//   }
// }
