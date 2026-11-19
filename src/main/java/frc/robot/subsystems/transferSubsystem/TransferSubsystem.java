package frc.robot.subsystems.transferSubsystem;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.subsystems.transferSubsystem.TransferIO.TransferInputs;
import frc.robot.subsystems.transferSubsystem.TransferConstants;
import frc.robot.subsystems.transferSubsystem.TransferConstants.FlipperPosition;

public class TransferSubsystem extends SubsystemBase {
    private final TransferIO io;
    private final TransferInputs inputs;  
    private FlipperPosition desiredFlipperPosition;
    private FlipperPosition flipperPositionLast;  

    public TransferSubsystem(TransferIO io) {
        this.io = io;
        this.inputs = new TransferInputs();
    }

    public FlipperPosition getFlipperPositionLast() {
        return flipperPositionLast;
    }

    public void setFlipperPosition(FlipperPosition flipperPosition) {
        this.desiredFlipperPosition = flipperPosition;
    }

    public boolean atDesiredPosition() {
        return flipperPositionLast ==  desiredFlipperPosition;
    }



}