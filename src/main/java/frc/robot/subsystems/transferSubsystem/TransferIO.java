package frc.robot.subsystems.transferSubsystem;

import frc.robot.subsystems.transferSubsystem.TransferConstants.FlipperPosition;

public interface TransferIO {
  public class TransferInputs {}

  public default void updateInputs(TransferInputs transferInputs) {}

  public void updateFlipperPosition(FlipperPosition flipperPosition);

  public void setServoSpeed(double speed);

  public void setIntakeSpeed(double speed);
}
