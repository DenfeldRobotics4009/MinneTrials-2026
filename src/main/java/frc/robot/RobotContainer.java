// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD
// license that can be found in the LICENSE file
// at the root directory of this project.

package frc.robot;

import com.pathplanner.lib.auto.AutoBuilder;
import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine;
import frc.robot.commands.DriveCommands;
import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.drive.DriveIO;
import frc.robot.subsystems.drive.DriveIOSim;
import frc.robot.subsystems.drive.DriveIOSpark;
import frc.robot.subsystems.drive.GyroIO;
import frc.robot.subsystems.drive.GyroIOPigeon2;
import frc.robot.subsystems.manipulatorSubsystem.ManipulatorConstants.ArmPositions;
import frc.robot.subsystems.manipulatorSubsystem.ManipulatorIO;
import frc.robot.subsystems.manipulatorSubsystem.ManipulatorIOSim;
import frc.robot.subsystems.manipulatorSubsystem.ManipulatorIOSpark;
import frc.robot.subsystems.manipulatorSubsystem.ManipulatorSubsystem;
// import frc.robot.subsystems.manipulatorSubsystem.ManipulatorConstants.ArmPositions;
// import frc.robot.subsystems.manipulatorSubsystem.ManipulatorIO;
// import frc.robot.subsystems.manipulatorSubsystem.ManipulatorIOSim;
// import frc.robot.subsystems.manipulatorSubsystem.ManipulatorIOSpark;
// import frc.robot.subsystems.manipulatorSubsystem.ManipulatorSubsystem;
import frc.robot.subsystems.transferSubsystem.TransferIO;
import frc.robot.subsystems.transferSubsystem.TransferIOSim;
import frc.robot.subsystems.transferSubsystem.TransferIOSpark;
import frc.robot.subsystems.transferSubsystem.TransferSubsystem;
import org.littletonrobotics.junction.networktables.LoggedDashboardChooser;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
  // Subsystems
  private final Drive drive;
  private final TransferSubsystem transferSubsystem;
  private final ManipulatorSubsystem manipulatorSubsystem;

  // Controllers
  private final CommandXboxController controllerOperator = new CommandXboxController(1);
  private final CommandXboxController controllerDrive = new CommandXboxController(0);

  // Dashboard inputs
  private final LoggedDashboardChooser<Command> autoChooser;

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    switch (Constants.currentMode) {
      case REAL:
        // Real robot, instantiate hardware IO implementations
        drive = new Drive(new DriveIOSpark(), new GyroIOPigeon2());
        transferSubsystem = new TransferSubsystem(new TransferIOSpark() {});
        manipulatorSubsystem = new ManipulatorSubsystem(new ManipulatorIOSpark());
        break;

      case SIM:
        // Sim robot, instantiate physics sim IO implementations
        drive = new Drive(new DriveIOSim(), new GyroIO() {});
        transferSubsystem = new TransferSubsystem(new TransferIO() {});
        manipulatorSubsystem = new ManipulatorSubsystem(new ManipulatorIO() {});
        break;

      default:
        // Replayed robot, disable IO implementations
        drive = new Drive(new DriveIO() {}, new GyroIO() {});
        transferSubsystem = new TransferSubsystem(new TransferIOSim());
        manipulatorSubsystem = new ManipulatorSubsystem(new ManipulatorIOSim());
        break;
    }

    // Set up auto routines
    autoChooser = new LoggedDashboardChooser<>("Auto Choices", AutoBuilder.buildAutoChooser());

    // Set up SysId routines
    autoChooser.addOption(
        "Drive Simple FF Characterization", DriveCommands.feedforwardCharacterization(drive));
    autoChooser.addOption(
        "Drive SysId (Quasistatic Forward)",
        drive.sysIdQuasistatic(SysIdRoutine.Direction.kForward));
    autoChooser.addOption(
        "Drive SysId (Quasistatic Reverse)",
        drive.sysIdQuasistatic(SysIdRoutine.Direction.kReverse));
    autoChooser.addOption(
        "Drive SysId (Dynamic Forward)", drive.sysIdDynamic(SysIdRoutine.Direction.kForward));
    autoChooser.addOption(
        "Drive SysId (Dynamic Reverse)", drive.sysIdDynamic(SysIdRoutine.Direction.kReverse));

    SmartDashboard.putData("Auto Chooser REAL", autoChooser.getSendableChooser());

    // Configure the button bindings
    configureButtonBindings();
  }

  /**
   * Use this method to define your button->command mappings. Buttons can be created by
   * instantiating a {@link GenericHID} or one of its subclasses ({@link
   * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then passing it to a {@link
   * edu.wpi.first.wpilibj2.command.button.JoystickButton}.
   */
  private void configureButtonBindings() {
    // Default command, normal arcade drive
    drive.setDefaultCommand(
        DriveCommands.arcadeDrive(
            drive, () -> -controllerDrive.getLeftY(), () -> -controllerDrive.getRightX()));

    // Intake
    controllerDrive.leftTrigger(0.1).onTrue(transferSubsystem.startIntakeCommand());
    controllerDrive.leftTrigger(0.1).onFalse(transferSubsystem.stopIntakeCommand());

    // Outtake
    controllerOperator.rightTrigger().onTrue(transferSubsystem.startOutakeCommand());
    controllerOperator.rightTrigger().onFalse(transferSubsystem.stopIntakeCommand());

    // controllerOperator.pov(180).onTrue(transferSubsystem.runServoTest(0.8));
    // controllerOperator.pov(180).onFalse(transferSubsystem.endServoTest(0.5));

    // Toggle the transfer flipper
    controllerDrive.a().onTrue(transferSubsystem.toggleFlipper());

    // Set the Arm position
    controllerOperator
        .a()
        .onTrue(manipulatorSubsystem.settarget(ArmPositions.ARMDOWNRETRACTED,
    transferSubsystem));
    controllerOperator
        .b()
        .onTrue(manipulatorSubsystem.settarget(ArmPositions.ARMMEDIUM, transferSubsystem));
    controllerOperator
        .x()
        .onTrue(manipulatorSubsystem.settarget(ArmPositions.ARMLOW, transferSubsystem));
    controllerOperator
        .y()
        .onTrue(manipulatorSubsystem.settarget(ArmPositions.ARMHIGH, transferSubsystem));

    // set manipulator motor speed
    controllerOperator.leftTrigger(0.1).whileTrue(manipulatorSubsystem.intakeManipulatorCommand());
    // // intake manipulator without going down
    controllerOperator.pov(0).whileTrue(manipulatorSubsystem.intakeManipulatorCommand());
    // // extends LA to pick up piece
    controllerOperator
        .leftTrigger(0.1)
        .onTrue(manipulatorSubsystem.settarget(ArmPositions.ARMDOWN, transferSubsystem));
    // // GGGGOOOOOOOOOOOOOOOOOOOOOOOAAAAAAAAAAAAAAAAAALLLLLLLLLLLLLLLLLLLLLL!!!!!!!!!!!!!!
    controllerDrive.rightTrigger(0.1).whileTrue(manipulatorSubsystem.outtakeManipulatorCommand());
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    return autoChooser.get();
  }
}
