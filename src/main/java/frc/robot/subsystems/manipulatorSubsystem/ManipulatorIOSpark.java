package frc.robot.subsystems.manipulatorSubsystem;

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

public class ManipulatorIOSpark implements ManipulatorIO {
  private final SparkMax pivotMotor =
      new SparkMax(ManipulatorConstants.pivotMotorID, MotorType.kBrushless);
  private final SparkMax linearActuatorMotor =
      new SparkMax(ManipulatorConstants.linearActuatorMotorID, MotorType.kBrushless);
  private final SparkMax manipulatorMotor =
      new SparkMax(ManipulatorConstants.manipulatorMotorID, MotorType.kBrushless);

  private final AbsoluteEncoder pivotEncoder = pivotMotor.getAbsoluteEncoder();
  private final AbsoluteEncoder linearActuatorEncoder = linearActuatorMotor.getAbsoluteEncoder();

  private final SparkClosedLoopController pivotMotorController =
      pivotMotor.getClosedLoopController();
  private final SparkClosedLoopController linearActuatorController =
      linearActuatorMotor.getClosedLoopController();

  public ManipulatorIOSpark() {
    var pivotConfig = new SparkMaxConfig();
    pivotConfig.idleMode(IdleMode.kBrake);
    pivotConfig.closedLoop.feedbackSensor(
        FeedbackSensor.kAbsoluteEncoder, pivotMotor.getDeviceId());
    pivotConfig
        .closedLoop
        .pid(
            ManipulatorConstants.pivotPidP,
            ManipulatorConstants.pivotPidI,
            ManipulatorConstants.pivotPidD)
        .feedForward
        .kS(ManipulatorConstants.pivotFeedForwardKS)
        .kCos(ManipulatorConstants.pivotFeedForwardKCos)
        .kCosRatio(ManipulatorConstants.pivotFeedForwardKCosRatio);

    pivotMotor.configure(
        pivotConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    var lAConfig = new SparkMaxConfig();
    lAConfig.idleMode(IdleMode.kBrake);
    lAConfig.closedLoop.feedbackSensor(FeedbackSensor.kAbsoluteEncoder, pivotMotor.getDeviceId());
    lAConfig.closedLoop.pid(
        ManipulatorConstants.actuatorPidP,
        ManipulatorConstants.actuatorPidI,
        ManipulatorConstants.actuatorPidD)
        .feedForward.kS(0.19);
    lAConfig.inverted(true);
    linearActuatorMotor.configure(
        lAConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    
  }

  @Override
  public void updateInputs(ManipulatorInputs manipulatorInputs) {
    manipulatorInputs.linearActuatorPosition = linearActuatorEncoder.getPosition();
    manipulatorInputs.pivotPosition = pivotEncoder.getPosition();
  }

  @Override
  public void setManipulatorSpeed(double speed) {
    manipulatorMotor.set(speed);
  }

  @Override
  public void updatePivotPidLoop(double pivotPosition) {
    pivotMotorController.setSetpoint(pivotPosition, ControlType.kPosition);
  }

  @Override
  public void updateActuatorPidLoop(double actuatorPosition) {
    linearActuatorController.setSetpoint(actuatorPosition, ControlType.kPosition);
  }
}
