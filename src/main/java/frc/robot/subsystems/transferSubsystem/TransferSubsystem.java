package frc.robot.subsystems.transferSubsystem;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.transferSubsystem.TransferConstants.FlipperPosition;
import frc.robot.subsystems.transferSubsystem.TransferConstants.IntakeState;
import frc.robot.subsystems.transferSubsystem.TransferIO.TransferInputs;

public class TransferSubsystem extends SubsystemBase {
  private final TransferIO io;
  private final TransferInputs inputs;
  public IntakeState intakeState = IntakeState.DOWN;
  
    public TransferSubsystem(TransferIO io) {
      this.io = io;
      this.inputs = new TransferInputs();
    }
  
    public Command startIntakeCommand() {
      return this.runOnce(
        () -> {
          if (intakeState == IntakeState.DOWN || intakeState == IntakeState.OUTAKE) {
            intakeState = IntakeState.INTAKE;
            io.setIntakeSpeed(TransferConstants.intakeSpeed);
          }
        }
      );
    }

    public Command stopIntakeCommand() {
      return this.runOnce(
        () -> {
          if (intakeState != IntakeState.INTAKE)  return;

            intakeState = IntakeState.DOWN;
            io.setIntakeSpeed(0);
        }
      );
    }

    public Command startOutakeCommand() {
      return this.runOnce(
        () -> {
          if (intakeState == IntakeState.DOWN || intakeState == IntakeState.INTAKE) {
            intakeState = IntakeState.OUTAKE;
            io.setIntakeSpeed(-TransferConstants.intakeSpeed);
          }
        }
      );
    }

    public Command stopOutakeCommand() {
      return this.runOnce(
        () -> {
          if (intakeState != IntakeState.OUTAKE) return;

          intakeState = IntakeState.DOWN;
          io.setIntakeSpeed(0);
        }
      );
    }

    public Command toggleFlipper() {
      return this.runOnce(() -> {
        if (intakeState == IntakeState.DOWN) {
          intakeState = IntakeState.UP;
        } else if (intakeState == IntakeState.UP) {
          intakeState = IntakeState.DOWN;
        }
      });
    }

  @Override
  public void periodic() {
    io.updateInputs(inputs);
    switch (intakeState) {
      case UP:
        io.setServoSpeed(-TransferConstants.servoSpeed);
        io.updateFlipperPosition(FlipperPosition.FlipUp);
        break;
      case DOWN:
        io.setServoSpeed(-TransferConstants.servoSpeed);
        io.updateFlipperPosition(FlipperPosition.FlipDown);
        break;
      case INTAKE:
        io.setServoSpeed(TransferConstants.servoSpeed);
        break;
      case OUTAKE:
        io.setServoSpeed(TransferConstants.servoSpeed);
        break;
    }
  }
}
