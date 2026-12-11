package frc.robot.subsystems.manipulatorSubsystem;

import org.littletonrobotics.junction.AutoLog;

public interface ManipulatorIO {
  @AutoLog
  public static class ManipulatorInputs {
    public double linearActuatorPosition;
    public double pivotPosition;

    public boolean linearActuatorAtSetpoint;
    public boolean pivotAtSetpoint;
  }

  public default void updateInputs(ManipulatorInputs manipulatorInputs) {}

  public default void setManipulatorSpeed(double speed) {}

  public default void updatePivotPidLoop(double pivotPosition) {}

  public default void updateActuatorPidLoop(double actuatorPosition) {}
}
