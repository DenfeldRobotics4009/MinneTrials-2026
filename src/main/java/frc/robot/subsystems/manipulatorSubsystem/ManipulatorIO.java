package frc.robot.subsystems.manipulatorSubsystem;

public interface ManipulatorIO {
  public class ManipulatorInputs {
    public double linearActuatorPosition;
    public double pivotPosition;
  }

  public default void updateInputs(ManipulatorInputs manipulatorInputs) {}

  public default void setManipulatorSpeed(double speed) {}

  public default void updatePivotPidLoop(double pivotPosition) {}

  public default void updateActuatorPidLoop(double actuatorPosition) {}
}
