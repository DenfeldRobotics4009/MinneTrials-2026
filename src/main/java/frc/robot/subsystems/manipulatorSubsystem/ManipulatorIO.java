package frc.robot.subsystems.manipulatorSubsystem;

public interface ManipulatorIO {
  public class ManipulatorInputs {
    public double linearActuatorPosition;
    public double pivotPosition;
  }

  public default void updateInputs(ManipulatorInputs manipulatorInputs) {}

  public void setManipulatorSpeed(double speed);

  public void updatePivotPidLoop(double pivotPosition);

  public void updateActuatorPidLoop(double actuatorPosition);
}
