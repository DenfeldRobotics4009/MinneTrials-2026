package frc.robot.subsystems.transferSubsystem;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import frc.robot.Constants;

public class TransferIOSpark implements TransferIO {
    private final SparkMax transferMotor = new SparkMax(TransferConstants.transferMotorID, MotorType.kBrushless);

    
}
