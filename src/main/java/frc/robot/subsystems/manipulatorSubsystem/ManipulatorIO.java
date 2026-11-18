package frc.robot.subsystems.manipulatorSubsystem;

public interface ManipulatorIO {
    public class ManipulatorInputs {
      public double manipulatorSpeed;
      public double linearActuatorPosition;
    }

    public default void updateInputs(ManipulatorInputs manipulatorInputs) {}

    public default void setPosition(int position) {}
}
