package frc.robot.subsystems.manipulatorSubsystem;

import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import frc.robot.Constants.ManipulatorConstants;

public class ManipulatorIOSpark implements ManipulatorIO{
    private final SparkMax pivotMotor = new SparkMax(ManipulatorConstants.pivotMotorID, MotorType.kBrushless);
    private final SparkMax linearActuatorMotor = new SparkMax(ManipulatorConstants.linearActuatorMotorID, MotorType.kBrushless);
    private final SparkMax manipulatorMotor = new SparkMax(ManipulatorConstants.manipulatorMotorID, MotorType.kBrushless);
    private final AbsoluteEncoder pivotEncoder = pivotMotor.getAbsoluteEncoder();
    private final AbsoluteEncoder linearActuatorEncoder = linearActuatorMotor.getAbsoluteEncoder();

    public ManipulatorIOSpark() {
        
    }
}
