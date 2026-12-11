package frc.robot.subsystems.manipulatorSubsystem;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.manipulatorSubsystem.ManipulatorConstants.ArmPositions;
import frc.robot.subsystems.manipulatorSubsystem.ManipulatorIO.ManipulatorInputs;

public class ManipulatorSubsystem extends SubsystemBase {
  private final ManipulatorIO io;
  private final ManipulatorInputs inputs;
  private ArmPositions armPositionDesired = ArmPositions.ARMDOWNRETRACTED;
  private ArmPositions armPositionLast = ArmPositions.ARMDOWNRETRACTED;

  public ManipulatorSubsystem(ManipulatorIO io) {
    this.io = io;
    this.inputs = new ManipulatorInputs();
  }

  public Command settarget(ArmPositions newArmPositions) {
    return this.runOnce(
        () -> {
          armPositionDesired = newArmPositions;
          // print and is set in SIM
          System.out.println("Desired pos: " + armPositionDesired.name());
          SmartDashboard.putString("Testing/Desired pos", armPositionDesired.name());
        });
  }

  public Command intakeManipulatorCommand() {
    return this.startEnd(
        () -> {
          io.setManipulatorSpeed(ManipulatorConstants.manipulatorMotorSpeed);
        },
        () -> {
          io.setManipulatorSpeed(0);
        });
  }

  public Command outtakeManipulatorCommand() {
    return this.startEnd(
        () -> {
          io.setManipulatorSpeed(-ManipulatorConstants.manipulatorMotorSpeed);
        },
        () -> {
          io.setManipulatorSpeed(0);
        });
  }

  public ArmPositions getArmPositionLast() {
    return armPositionLast;
  }

  public boolean atDesiredPosition() {
    return armPositionLast == armPositionDesired;
  }

  public void setManipulatorSpeed(double speed) {
    io.setManipulatorSpeed(speed);
  }

  private void goToLastPivotPosition() {
    io.updatePivotPidLoop(armPositionLast.pivotPosition);
  }

  private void goToDesiredLinearActuatorPos() {
    io.updateActuatorPidLoop(armPositionDesired.linearActuatorPosition);
  }

  private void retractLinearActuator() {
    io.updateActuatorPidLoop(0);
  }

  private void goToDesiredPivotPos() {
    io.updatePivotPidLoop(armPositionDesired.pivotPosition);
  }

  @Override
  public void periodic() {
    io.updateInputs(inputs);

    boolean pivotAtGoal =
        Math.abs(inputs.pivotPosition - armPositionDesired.pivotPosition) <= 0.1
            && inputs.pivotAtSetpoint;

    if (!pivotAtGoal) {
      retractLinearActuator();

      boolean actuatorRetracted = Math.abs(inputs.linearActuatorPosition) <= 0.05;
      if (actuatorRetracted) {
        goToDesiredPivotPos();
      } else {
        goToLastPivotPosition();
      }

      return;
    }
    goToDesiredPivotPos();
    goToDesiredLinearActuatorPos();

    boolean actuatorAtGoal =
        Math.abs(inputs.linearActuatorPosition - armPositionDesired.linearActuatorPosition) <= 0.05
            && inputs.linearActuatorAtSetpoint;

    if (actuatorAtGoal && armPositionLast != armPositionDesired) {
      armPositionLast = armPositionDesired;
      System.out.println("Reached desired position: " + armPositionLast.name());
    }
  }
}
