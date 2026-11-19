package frc.robot.subsystems.transferSubsystem;

import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

public class TransferIOSpark implements TransferIO {
  private final SparkMax transferMotor =
      new SparkMax(TransferConstants.transferMotorID, MotorType.kBrushless);
  private final AbsoluteEncoder flipperEncoder = transferMotor.getAbsoluteEncoder();

  public void setIntakeSpeed(double speed) {
    transferMotor.set(speed);
  }
}
