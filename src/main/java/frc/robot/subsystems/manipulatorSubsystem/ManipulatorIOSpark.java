package frc.robot.subsystems.manipulatorSubsystem;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj.DigitalInput;

public class ManipulatorIOSpark implements ManipulatorIO {
  private final SparkMax pivotMotor =
      new SparkMax(ManipulatorConstants.pivotMotorID, MotorType.kBrushless);
  private final SparkMax linearActuatorMotor =
      new SparkMax(ManipulatorConstants.linearActuatorMotorID, MotorType.kBrushless);
  private final SparkMax manipulatorMotor =
      new SparkMax(ManipulatorConstants.manipulatorMotorID, MotorType.kBrushless);

  private final RelativeEncoder pivotEncoder = pivotMotor.getEncoder();
  private final RelativeEncoder linearActuatorEncoder = linearActuatorMotor.getAlternateEncoder();

  private final SparkClosedLoopController pivotMotorController =
      pivotMotor.getClosedLoopController();
  private final SparkClosedLoopController linearActuatorController =
      linearActuatorMotor.getClosedLoopController();

  private final DigitalInput limitSwitch = new DigitalInput(1);

  public ManipulatorIOSpark() {
    var pivotConfig = new SparkMaxConfig();
    pivotConfig.idleMode(IdleMode.kBrake);
    pivotConfig.inverted(true);
    // pivotConfig.closedLoop.feedbackSensor(
    //     FeedbackSensor.kAlternateOrExternalEncoder, pivotMotor.getDeviceId());
    pivotConfig
        .closedLoop
        .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
        .pid(
            ManipulatorConstants.pivotPidP,
            ManipulatorConstants.pivotPidI,
            ManipulatorConstants.pivotPidD)
        .feedForward
        .kS(ManipulatorConstants.pivotFeedForwardKS)
        .kCos(ManipulatorConstants.pivotFeedForwardKCos)
        .kCosRatio(ManipulatorConstants.pivotFeedForwardKCosRatio);
    pivotConfig
        .closedLoop
        .maxMotion
        .cruiseVelocity(ManipulatorConstants.pivotMaxVelocity)
        .maxAcceleration(ManipulatorConstants.pivotMaxAcceleration)
        .allowedProfileError(0.1);
    pivotMotor.configure(
        pivotConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    var lAConfig = new SparkMaxConfig();
    lAConfig.idleMode(IdleMode.kBrake);
    lAConfig.closedLoop.feedbackSensor(
        FeedbackSensor.kAlternateOrExternalEncoder, linearActuatorMotor.getDeviceId());
    lAConfig
        .closedLoop
        .feedbackSensor(FeedbackSensor.kAlternateOrExternalEncoder)
        .pid(
            ManipulatorConstants.actuatorPidP,
            ManipulatorConstants.actuatorPidI,
            ManipulatorConstants.actuatorPidD)
        .feedForward
        .kS(0.19);
    lAConfig
        .closedLoop
        .maxMotion
        .cruiseVelocity(ManipulatorConstants.actuatorMaxVelocity)
        .maxAcceleration(ManipulatorConstants.actuatorMaxAcceleration)
        .allowedProfileError(0.1);
    lAConfig.inverted(true);
    lAConfig
        .alternateEncoder
        .measurementPeriod(10)
        .countsPerRevolution(8192)
        .averageDepth(2)
        .inverted(true);

    linearActuatorMotor.configure(
        lAConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    pivotEncoder.setPosition(ManipulatorConstants.ArmPositions.ARMDOWN.pivotPosition);
  }

  @Override
  public void updateInputs(ManipulatorInputs manipulatorInputs) {
    manipulatorInputs.linearActuatorPosition = linearActuatorEncoder.getPosition();
    manipulatorInputs.pivotPosition = pivotEncoder.getPosition();

    manipulatorInputs.linearActuatorAtSetpoint = linearActuatorController.isAtSetpoint();
    manipulatorInputs.pivotAtSetpoint = pivotMotorController.isAtSetpoint();
    if (limitSwitch.get()) {
      //
      // pivotEncoder.setPosition(ManipulatorConstants.ArmPositions.ARMDOWNRETRACTED.pivotPosition);
    }
  }

  @Override
  public void setManipulatorSpeed(double speed) {
    manipulatorMotor.set(speed);
  }

  @Override
  public void updatePivotPidLoop(double pivotPosition) {
    pivotMotorController.setSetpoint(pivotPosition, ControlType.kMAXMotionPositionControl);
  }

  @Override
  public void updateActuatorPidLoop(double actuatorPosition) {
    linearActuatorController.setSetpoint(actuatorPosition, ControlType.kPosition);
  }
}
