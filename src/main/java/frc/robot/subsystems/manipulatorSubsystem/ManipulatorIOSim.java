package frc.robot.subsystems.manipulatorSubsystem;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.sim.SparkMaxSim;
import com.revrobotics.sim.SparkRelativeEncoderSim;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.system.plant.LinearSystemId;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.simulation.DCMotorSim;
import edu.wpi.first.wpilibj.simulation.SingleJointedArmSim;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

public class ManipulatorIOSim implements ManipulatorIO {

  private static final double LOOP_PERIOD_SECONDS = 0.02;

  private static final double PIVOT_GEAR_RATIO = 36.0;
  private static final double PIVOT_MIN_ANGLE_RAD = -Math.PI / 2.0;
  private static final double PIVOT_MAX_ANGLE_RAD = Math.PI / 4.0;

  private final DCMotor pivotGearbox = DCMotor.getNEO(1);
  private final DCMotor actuatorGearbox = DCMotor.getNeo550(1);
  private final DCMotor manipulatorGearbox = DCMotor.getNeo550(1);

  private final SparkMax pivotMotor =
      new SparkMax(ManipulatorConstants.pivotMotorID, MotorType.kBrushless);
  private final SparkMax linearActuatorMotor =
      new SparkMax(ManipulatorConstants.linearActuatorMotorID, MotorType.kBrushless);
  private final SparkMax manipulatorMotor =
      new SparkMax(ManipulatorConstants.manipulatorMotorID, MotorType.kBrushless);

  private final SparkMaxSim pivotMotorSim = new SparkMaxSim(pivotMotor, pivotGearbox);
  private final SparkMaxSim linearActuatorMotorSim =
      new SparkMaxSim(linearActuatorMotor, actuatorGearbox);
  private final SparkMaxSim manipulatorMotorSim =
      new SparkMaxSim(manipulatorMotor, manipulatorGearbox);

  private final SparkRelativeEncoderSim linearActuatorEncoderSim =
      linearActuatorMotorSim.getRelativeEncoderSim();

  private final SparkClosedLoopController pivotMotorController =
      pivotMotor.getClosedLoopController();
  private final SparkClosedLoopController linearActuatorController =
      linearActuatorMotor.getClosedLoopController();

  private final SingleJointedArmSim pivotPlant =
      new SingleJointedArmSim(
          pivotGearbox,
          PIVOT_GEAR_RATIO, // Gear ratio
          .6, // Arm moment of inertia in kg·m²
          0.6, // Arm length in meters
          PIVOT_MIN_ANGLE_RAD,
          PIVOT_MAX_ANGLE_RAD,
          false, // Simulate gravity
          PIVOT_MIN_ANGLE_RAD); // Start with the arm down

  private final DCMotorSim actuatorPlant =
      new DCMotorSim(
          LinearSystemId.createDCMotorSystem(actuatorGearbox, 0.001, 1.0), actuatorGearbox);

  private final DCMotorSim manipulatorPlant =
      new DCMotorSim(
          LinearSystemId.createDCMotorSystem(manipulatorGearbox, 0.001, 1.0), manipulatorGearbox);

  public ManipulatorIOSim() {
    var pivotConfig = new SparkMaxConfig();
    pivotConfig.idleMode(IdleMode.kBrake);
    // pivotConfig.closedLoop.feedbackSensor(
    // FeedbackSensor.kAlternateOrExternalEncoder, pivotMotor.getDeviceId());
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

    pivotMotorSim.setPosition(pivotPlant.getAngleRads() * PIVOT_GEAR_RATIO / (2.0 * Math.PI));
    linearActuatorMotorSim.setPosition(0.0);
  }

  private void advanceSimulation() {
    double batteryVoltage = RobotController.getBatteryVoltage();

    pivotPlant.setInputVoltage(pivotMotorSim.getAppliedOutput() * batteryVoltage);

    pivotPlant.update(LOOP_PERIOD_SECONDS);
    double pivotMotorRpm =
        pivotPlant.getVelocityRadPerSec() * PIVOT_GEAR_RATIO * 60.0 / (2.0 * Math.PI);
    pivotMotorSim.iterate(pivotMotorRpm, batteryVoltage, LOOP_PERIOD_SECONDS);

    actuatorPlant.setInputVoltage(linearActuatorMotorSim.getAppliedOutput() * batteryVoltage);
    actuatorPlant.update(LOOP_PERIOD_SECONDS);
    linearActuatorMotorSim.iterate(
        actuatorPlant.getAngularVelocityRPM(), batteryVoltage, LOOP_PERIOD_SECONDS);

    manipulatorPlant.setInputVoltage(manipulatorMotorSim.getAppliedOutput() * batteryVoltage);
    manipulatorPlant.update(LOOP_PERIOD_SECONDS);
    manipulatorMotorSim.iterate(
        manipulatorPlant.getAngularVelocityRPM(), batteryVoltage, LOOP_PERIOD_SECONDS);
  }

  // called in subsystems periodic method
  @Override
  public void updateInputs(ManipulatorInputs manipulatorInputs) {
    advanceSimulation();
    manipulatorInputs.linearActuatorPosition = linearActuatorEncoderSim.getPosition();
    SmartDashboard.putNumber(
        "Testing/LinearActuatorPosition", manipulatorInputs.linearActuatorPosition);
    manipulatorInputs.pivotPosition = pivotMotorSim.getPosition();
    SmartDashboard.putNumber("Testing/PivotPosition", manipulatorInputs.pivotPosition);
    System.out.println(
        "Linear Actuator Position: "
            + manipulatorInputs.linearActuatorPosition
            + ", Pivot Position: "
            + manipulatorInputs.pivotPosition);

    manipulatorInputs.linearActuatorAtSetpoint =
        Math.abs(linearActuatorMotorSim.getSetpoint() - manipulatorInputs.linearActuatorPosition)
            < 0.1; //use isatsetpoint instead for real
    SmartDashboard.putBoolean(
        "Testing/LinearActuatorAtSetpoint", manipulatorInputs.linearActuatorAtSetpoint);
    manipulatorInputs.pivotAtSetpoint =
        Math.abs(pivotMotorSim.getSetpoint() - manipulatorInputs.pivotPosition) < 0.1; //use isatsetpoint instead for real
    SmartDashboard.putBoolean("Testing/PivotAtSetpoint", manipulatorInputs.pivotAtSetpoint);
  }

  @Override
  public void setManipulatorSpeed(double speed) {
    manipulatorMotorSim.setAppliedOutput(speed);
  }

  @Override
  public void updatePivotPidLoop(double pivotPosition) {
    pivotMotorController.setSetpoint(pivotPosition, ControlType.kMAXMotionPositionControl);
    System.out.println("Pivot setpoint: " + pivotPosition);
  }

  @Override
  public void updateActuatorPidLoop(double actuatorPosition) {
    linearActuatorController.setSetpoint(actuatorPosition, ControlType.kMAXMotionPositionControl);
    System.out.println("Linear Actuator setpoint: " + actuatorPosition);
  }
}
