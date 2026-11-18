package frc.robot.subsystems.manipulatorSubsystem;

import frc.robot.Constants.ManipulatorConstants;

public interface ManipulatorIO {
    public class ManipulatorInputs {
      public double manipulatorSpeed;
      public double linearActuatorPosition;
    }

  public default void updateInputs(ManipulatorInputs manipulatorInputs) {}

  public default void setPosition(ManipulatorConstants.ArmPositions position) {}
}
