// package frc.robot.subsystems.manipulatorSubsystem;

// import com.revrobotics.PersistMode;
// import com.revrobotics.ResetMode;
// import com.revrobotics.sim.SparkAbsoluteEncoderSim;
// import com.revrobotics.sim.SparkRelativeEncoderSim;
// import com.revrobotics.spark.FeedbackSensor;
// import com.revrobotics.spark.SparkBase.ControlType;
// import com.revrobotics.spark.SparkClosedLoopController;
// import com.revrobotics.spark.SparkLowLevel.MotorType;
// import com.revrobotics.spark.SparkMax;
// import com.revrobotics.spark.SparkSim;
// import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
// import com.revrobotics.spark.config.SparkMaxConfig;
// import edu.wpi.first.math.system.plant.DCMotor;

// public class ManipulatorIOSim implements ManipulatorIO {
//   private final SparkMax pivotMotor =
//       new SparkMax(ManipulatorConstants.pivotMotorID, MotorType.kBrushless);
//   private final SparkMax linearActuatorMotor =
//       new SparkMax(ManipulatorConstants.linearActuatorMotorID, MotorType.kBrushless);
//   private final SparkMax manipulatorMotor =
//       new SparkMax(ManipulatorConstants.manipulatorMotorID, MotorType.kBrushless);

//   private final SparkSim pivotMotorSim = new SparkSim(pivotMotor, DCMotor.getNEO(1));
//   private final SparkSim linearActuatorMotorSim =
//       new SparkSim(linearActuatorMotor, DCMotor.getNeo550(1));
//   private final SparkSim manipulatorMotorSim = new SparkSim(manipulatorMotor,
// DCMotor.getNeo550(1));

//   private final SparkRelativeEncoderSim pivotEncoderSim = pivotMotorSim.getRelativeEncoderSim();
//   private final SparkAbsoluteEncoderSim linearActuatorEncoderSim =
//       linearActuatorMotorSim.getAbsoluteEncoderSim();

//   private final SparkClosedLoopController pivotMotorController =
//       pivotMotor.getClosedLoopController();
//   private final SparkClosedLoopController linearActuatorController =
//       linearActuatorMotor.getClosedLoopController();

//   public ManipulatorIOSim() {
//     var pivotConfig = new SparkMaxConfig();
//     pivotConfig.idleMode(IdleMode.kBrake);
//     pivotConfig.closedLoop.feedbackSensor(
//         FeedbackSensor.kAbsoluteEncoder, pivotMotor.getDeviceId());
//     pivotConfig.closedLoop.pid(
//         ManipulatorConstants.pivotPidP,
//         ManipulatorConstants.pivotPidI,
//         ManipulatorConstants.pivotPidD);
//     pivotMotor.configure(
//         pivotConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

//     var lAConfig = new SparkMaxConfig();
//     lAConfig.idleMode(IdleMode.kBrake);
//     lAConfig.closedLoop.feedbackSensor(FeedbackSensor.kAbsoluteEncoder,
// pivotMotor.getDeviceId());
//     lAConfig.closedLoop.pid(
//         ManipulatorConstants.actuatorPidP,
//         ManipulatorConstants.actuatorPidI,
//         ManipulatorConstants.actuatorPidD);
//     linearActuatorMotor.configure(
//         lAConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
//   }

//   @Override
//   public void updateInputs(ManipulatorInputs manipulatorInputs) {
//     manipulatorInputs.linearActuatorPosition = linearActuatorEncoderSim.getPosition();
//     manipulatorInputs.pivotPosition = pivotEncoderSim.getPosition();
//   }

//   @Override
//   public void setManipulatorSpeed(double speed) {
//     manipulatorMotorSim.setAppliedOutput(speed);
//   }

//   @Override
//   public void updatePivotPidLoop(double pivotPosition) {
//     pivotMotorController.setSetpoint(pivotPosition, ControlType.kPosition);
//   }

//   @Override
//   public void updateActuatorPidLoop(double actuatorPosition) {
//     linearActuatorController.setSetpoint(actuatorPosition, ControlType.kPosition);
//   }
// }
