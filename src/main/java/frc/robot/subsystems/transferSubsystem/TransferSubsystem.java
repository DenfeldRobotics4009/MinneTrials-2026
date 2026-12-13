package frc.robot.subsystems.transferSubsystem;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.transferSubsystem.TransferConstants.FlipperPosition;
import frc.robot.subsystems.transferSubsystem.TransferIO.TransferInputs;

public class TransferSubsystem extends SubsystemBase {
  private final TransferIO io;
  private final TransferInputs inputs;
  public FlipperPosition flipperPosition = FlipperPosition.FlipDown;

  public TransferSubsystem(TransferIO io) {
    this.io = io;
    this.inputs = new TransferInputs();
  }

  public Command startIntakeCommand() {
    return this.runOnce(
        () -> {
          if (flipperPosition == FlipperPosition.FlipDown) {
            io.setIntakeSpeed(TransferConstants.intakeSpeed);
          }
        });
  }

  public Command stopIntakeCommand() {
    return this.runOnce(
        () -> {
          io.setIntakeSpeed(0);
        });
  }

  public Command startOutakeCommand() {
    return this.runOnce(
        () -> {
          io.setIntakeSpeed(-TransferConstants.intakeSpeed);
        });
  }

  public Command toggleFlipper() {
    return this.runOnce(
        () -> {
          if (flipperPosition == FlipperPosition.FlipDown) {
            io.setIntakeSpeed(0);
            flipperPosition = FlipperPosition.FlipUp;
          } else if (flipperPosition == FlipperPosition.FlipUp) {
            flipperPosition = FlipperPosition.FlipDown;
          }
        });
  }

  // public Command runServoTest(double startSpeed) {
  //   return this.runOnce(
  //       () -> {
  //         io.setServoSpeed(startSpeed);
  //       });
  // }

  // public Command endServoTest(double endSpeed) {
  //   return this.runOnce(
  //       () -> {
  //         io.setServoSpeed(endSpeed);
  //       });
  // }

  @Override
  public void periodic() {
    io.updateInputs(inputs);
    io.updateFlipperPosition(flipperPosition);
  }
}
