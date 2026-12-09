package frc.robot.subsystems.transferSubsystem;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.transferSubsystem.TransferConstants.FlipperPosition;
import frc.robot.subsystems.transferSubsystem.TransferConstants.IntakeState;
import frc.robot.subsystems.transferSubsystem.TransferIO.TransferInputs;

public class TransferSubsystem extends SubsystemBase {
  private final TransferIO io;
  private final TransferInputs inputs;
  public IntakeState intakeState = IntakeState.STOP;

  public TransferSubsystem(TransferIO io) {
    this.io = io;
    this.inputs = new TransferInputs();
  }

  public Command startIntakeCommand() {
    return this.runOnce(
        () -> {
          if (intakeState == IntakeState.STOP || intakeState == IntakeState.OUTAKE) {
            intakeState = IntakeState.INTAKE;
            io.setIntakeSpeed(TransferConstants.intakeSpeed);
          }
        });
  }

  public Command stopIntakeCommand() {
    return this.runOnce(
        () -> {
          if (intakeState != IntakeState.INTAKE) return;

          intakeState = IntakeState.STOP;
          io.setIntakeSpeed(0);
        });
  }

  public Command startOutakeCommand() {
    return this.runOnce(
        () -> {
          if (intakeState == IntakeState.STOP || intakeState == IntakeState.INTAKE) {
            intakeState = IntakeState.OUTAKE;
            io.setIntakeSpeed(-TransferConstants.intakeSpeed);
          }
        });
  }

  public Command stopOutakeCommand() {
    return this.runOnce(
        () -> {
          if (intakeState != IntakeState.OUTAKE) return;

          intakeState = IntakeState.STOP;
          io.setIntakeSpeed(0);
        });
  }

  public Command toggleFlipper() {
    return this.runOnce(
        () -> {
          if (intakeState == IntakeState.STOP) {
            intakeState = IntakeState.UP;
          } else if (intakeState == IntakeState.UP) {
            intakeState = IntakeState.DOWN;
          }
        });
  }

  public Command runServoTest(double startSpeed) {
    return this.runOnce(
        () -> {
          io.setServoSpeed(startSpeed);
        });
  }

  public Command endServoTest(double endSpeed) {
    return this.runOnce(
        () -> {
          io.setServoSpeed(endSpeed);
        });
  }

  @Override
  public void periodic() {
    io.updateInputs(inputs);
    if (io.getFlipperEncoder() > TransferConstants.flipperDownLow
        && io.getFlipperEncoder() < TransferConstants.flipperDownHigh
        && intakeState == IntakeState.DOWN) {
      intakeState = TransferConstants.IntakeState.STOP;
    }
    switch (intakeState) {
      case UP:
        io.setServoSpeed(TransferConstants.servoSpeedBackward);
        io.updateFlipperPosition(FlipperPosition.FlipUp);
        break;
      case DOWN:
        io.setServoSpeed(TransferConstants.servoSpeedBackward);
        io.updateFlipperPosition(FlipperPosition.FlipDown);
        break;
      case INTAKE:
        io.setServoSpeed(TransferConstants.servoSpeedForeward);
        break;
      case OUTAKE:
        io.setServoSpeed(TransferConstants.servoSpeedForeward);
        break;
      case STOP:
        io.setIntakeSpeed(0);
        io.setServoSpeed(0.5);
    }
  }
}
