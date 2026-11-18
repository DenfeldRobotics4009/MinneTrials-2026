package frc.robot.subsystems.transferSubsystem;

public class TransferConstants {

    public static final int transferMotorID = 5;

    public enum FlipperPosition {
      FlipUp(0),
      FlipDown(1);
      private final double flipperPosition;

      FlipperPosition(double flipperPosition) {
        this.flipperPosition = flipperPosition;
      }
    
    }

    public static final double intakeSpeed = .75;


}
