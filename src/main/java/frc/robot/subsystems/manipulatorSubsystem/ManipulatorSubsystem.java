package frc.robot.subsystems.manipulatorSubsystem;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ManipulatorConstants.ArmPositions;
import frc.robot.subsystems.manipulatorSubsystem.ManipulatorIO.ManipulatorInputs;

public class ManipulatorSubsystem extends SubsystemBase{
    private final ManipulatorIO io;
    private final ManipulatorInputs inputs;
    private ArmPositions armPositionDesired;
    private ArmPositions armPositionLast;

    public ManipulatorSubsystem(ManipulatorIO io) {
        this.io = io;
        this.inputs = new ManipulatorInputs();
    }

    public void setArmPosition(ArmPositions armPosition) {
        this.armPositionDesired = armPosition;
    }

    public ArmPositions getArmPositionLast() {
        return armPositionLast;
    }

    public boolean atDesiredPosition() {
        return armPositionLast == armPositionDesired;
    }

    private void goToLastPivotPosition() {
        
    }

    private void goToDesiredLinearActuatorPos() {
        // MOTOR SPEED: OUT = NEGATIVE, IN = POSITIVE
    }

    private void retractLinearActuator() {
        
    }

    private void goToDesiredPivotPos() {

    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);

        if (!atDesiredPosition()) {
            if (inputs.linearActuatorPosition == 0) {
                goToDesiredPivotPos();
                // TODO if at target update last position
            } else {
                retractLinearActuator();
                goToLastPivotPosition();
            }
        } else {
            goToDesiredLinearActuatorPos();
            goToLastPivotPosition();
        }
    }
}
