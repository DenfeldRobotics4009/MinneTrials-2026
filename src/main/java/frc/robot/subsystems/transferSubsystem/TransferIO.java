package frc.robot.subsystems.transferSubsystem;

import frc.robot.subsystems.transferSubsystem.TransferConstants.FlipperPosition;
import org.littletonrobotics.junction.AutoLog;

public interface TransferIO {
  @AutoLog
  public class TransferInputs {
    public double FlipperPosition;
  }

  public default void updateInputs(TransferInputs transferInputs) {}

  public default void updateFlipperPosition(FlipperPosition flipperPosition) {}

  // public default void setServoPosition(double position) {}

  public default void setIntakeSpeed(double speed) {}

  public default double getFlipperEncoder() {
    return 0;
  }
}
