package frc.robot.subsystems.transferSubsystem;

import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
// import frc.robot.subsystems.manipulatorSubsystem.ManipulatorConstants;
import frc.robot.subsystems.transferSubsystem.TransferConstants.FlipperPosition;

public class TransferIOSpark implements TransferIO {
  private final SparkMax intakeMotor =
      new SparkMax(TransferConstants.intakeMotorID, MotorType.kBrushless);
  // private final Servo gearboxServo = new Servo(TransferConstants.gearboxServoID);
  private final SparkMax flipperMotor =
      new SparkMax(TransferConstants.flipperMotorID, MotorType.kBrushless);
  private final AbsoluteEncoder flipperEncoder = flipperMotor.getAbsoluteEncoder();

  private final SparkClosedLoopController flipperMotorController =
      flipperMotor.getClosedLoopController();

  public TransferIOSpark() {
    var flipperConfig = new SparkMaxConfig();
    flipperConfig.idleMode(IdleMode.kBrake);
    flipperConfig.closedLoop.feedbackSensor(FeedbackSensor.kAbsoluteEncoder);
    flipperConfig.closedLoop.pid(
        TransferConstants.flipperPidP,
        TransferConstants.flipperPidI,
        TransferConstants.flipperPidD);
    flipperConfig
        .inverted(false)
        .closedLoop
        .maxMotion
        .cruiseVelocity(TransferConstants.flipperMaxVelocity)
        .maxAcceleration(TransferConstants.flipperMaxAcceleration);
    // .allowedProfileError(TransferConstants.allowedClosedLoopEror);
    flipperMotor.configure(
        flipperConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    // gearboxServo.set(0);

  }

  @Override
  public void setIntakeSpeed(double speed) {
    intakeMotor.set(speed);
  }

  @Override
  public void updateFlipperPosition(FlipperPosition flipperPosition) {
    if (flipperPosition == FlipperPosition.FlipUp
        && flipperEncoder.getPosition() < FlipperPosition.FlipUp.flipperPosition) {
      flipperMotor.set(.15);
    } else if (flipperPosition == FlipperPosition.FlipDown
        && flipperEncoder.getPosition() > FlipperPosition.FlipDown.flipperPosition) {
      flipperMotor.set(-.1);
    } else {
      flipperMotor.set(0);
    }
  }

  // @Override
  // public void setServoPosition(double position) {
  //   // gearboxServo.setBoundsMicroseconds(2000, 0, 0, 0, 1000);
  //   gearboxServo.set(position);
  // }

  @Override
  public double getFlipperEncoder() {
    return flipperEncoder.getPosition();
  }
}
