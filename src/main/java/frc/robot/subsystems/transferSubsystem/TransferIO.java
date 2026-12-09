package frc.robot.subsystems.transferSubsystem;

import frc.robot.subsystems.transferSubsystem.TransferConstants.FlipperPosition;

public interface TransferIO {
  public class TransferInputs {}

  public default void updateInputs(TransferInputs transferInputs) {}

  public default void updateFlipperPosition(FlipperPosition flipperPosition) {}

  public default void setServoSpeed(double speed) {}

  public default void setIntakeSpeed(double speed) {}

  public default double getFlipperEncoder() {
    return 0;
  }
}
