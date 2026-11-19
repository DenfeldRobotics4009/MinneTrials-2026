package frc.robot.subsystems.manipulatorSubsystem;

import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import frc.robot.subsystems.manipulatorSubsystem.ManipulatorConstants.ArmPositions;

public class ManipulatorIOSpark implements ManipulatorIO {
  private final SparkMax pivotMotor =
      new SparkMax(ManipulatorConstants.pivotMotorID, MotorType.kBrushless);
  private final SparkMax linearActuatorMotor =
      new SparkMax(ManipulatorConstants.linearActuatorMotorID, MotorType.kBrushless);
  private final SparkMax manipulatorMotor =
      new SparkMax(ManipulatorConstants.manipulatorMotorID, MotorType.kBrushless);
  private final AbsoluteEncoder pivotEncoder = pivotMotor.getAbsoluteEncoder();
  private final AbsoluteEncoder linearActuatorEncoder = linearActuatorMotor.getAbsoluteEncoder();

  private ArmPositions armPositionDesired;

  public ManipulatorIOSpark() {}

  @Override
  public void updateInputs(ManipulatorInputs manipulatorInputs) {
    manipulatorInputs.linearActuatorPosition = linearActuatorEncoder.getPosition();
    manipulatorInputs.pivotPosition = pivotEncoder.getPosition();
  }

  @Override
  public void setManipulatorSpeed(double speed) {
    manipulatorMotor.set(speed);
  }

  @Override
  public void setPosition(ArmPositions position) {
    armPositionDesired = position;
  }

  @Override
  public void updatePidLoop() {
    linearActuatorMotor
        .getClosedLoopController()
        .setSetpoint(armPositionDesired.linearActuatorPosition, ControlType.kPosition);
    pivotMotor
        .getClosedLoopController()
        .setSetpoint(armPositionDesired.pivotPosition, ControlType.kPosition);
  }
}
