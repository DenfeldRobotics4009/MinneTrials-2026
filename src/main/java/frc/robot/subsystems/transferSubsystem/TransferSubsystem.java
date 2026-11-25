package frc.robot.subsystems.transferSubsystem;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.transferSubsystem.TransferConstants.FlipperPosition;
import frc.robot.subsystems.transferSubsystem.TransferIO.TransferInputs;

public class TransferSubsystem extends SubsystemBase {
  private final TransferIO io;
  private final TransferInputs inputs;
  private FlipperPosition desiredFlipperPosition;
  private static FlipperPosition flipperPositionLast;

  public TransferSubsystem(TransferIO io) {
    this.io = io;
    this.inputs = new TransferInputs();
  }

  public static FlipperPosition getFlipperPositionLast() {
    return flipperPositionLast;
  }

  public void setFlipperPosition(FlipperPosition flipperPosition) {
    this.desiredFlipperPosition = flipperPosition;
  }

  public void setServoSpeed(double speed) {
    io.setServoSpeed(speed);
  }

  @Override
  public void periodic() {
    io.updateInputs(inputs);
    io.updateFlipperPosition(desiredFlipperPosition);
  }
}
