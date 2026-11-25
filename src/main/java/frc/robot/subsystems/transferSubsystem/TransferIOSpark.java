package frc.robot.subsystems.transferSubsystem;

import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj.Servo;
import frc.robot.subsystems.transferSubsystem.TransferConstants.FlipperPosition;

public class TransferIOSpark implements TransferIO {
  private final SparkMax transferMotor =
      new SparkMax(TransferConstants.transferMotorID, MotorType.kBrushless);
  private final AbsoluteEncoder flipperEncoder = transferMotor.getAbsoluteEncoder();
  private final Servo gearboxServo = new Servo(TransferConstants.gearboxServoID);

  private final SparkClosedLoopController transferMotorController =
      transferMotor.getClosedLoopController();

  public TransferIOSpark() {
    var config = new SparkMaxConfig();
    config.idleMode(IdleMode.kBrake);
    config.closedLoop.feedbackSensor(FeedbackSensor.kAbsoluteEncoder, transferMotor.getDeviceId());
    config.closedLoop.pid(
        TransferConstants.flipperPidP,
        TransferConstants.flipperPidI,
        TransferConstants.flipperPidD);
    transferMotor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  public void setIntakeSpeed(double speed) {
    transferMotor.set(
        speed * ((TransferSubsystem.getFlipperPositionLast() == FlipperPosition.FlipUp) ? 0 : 1));
  }

  @Override
  public void updateFlipperPosition(FlipperPosition flipperPosition) {
    transferMotorController.setSetpoint(flipperPosition.flipperPosition, ControlType.kPosition);
  }

  @Override
  public void setServoSpeed(double speed) {
    gearboxServo.set(speed);
  }
}
