package frc.robot;

import edu.wpi.first.wpilibj2.command.Commands;
import frc.lib.joysticks.XboxDriver;
import frc.lib.joysticks.XboxOperator;
import frc.robot.subsystems.SuperStructure;
import frc.robot.subsystems.SuperStructure.SuperStructureWantedState;
import frc.robot.subsystems.drive.TankDrive;
import frc.robot.subsystems.drive.TankDriveSparkIO;
import frc.robot.subsystems.intake.Intake;
import frc.robot.subsystems.intake.IntakeSparkIO;
import frc.robot.subsystems.shooter.Shooter;
import frc.robot.subsystems.shooter.ShooterSparkIO;

public class RobotContainer {
    private final XboxDriver driver;
    private final XboxOperator operator;

    private final Shooter shooter;
    private final ShooterSparkIO shooterIO;

    private final SuperStructure superStructure;

    private final Intake intake;
    private final IntakeSparkIO intakeIO;

    private final TankDrive tankDrive;
    private final TankDriveSparkIO tankDriveIO;

    public RobotContainer() {
        driver = new XboxDriver();
        operator = new XboxOperator();

        shooterIO = new ShooterSparkIO();
        shooter = new Shooter(shooterIO);

        intakeIO = new IntakeSparkIO();
        intake = new Intake(intakeIO);

        tankDriveIO = new TankDriveSparkIO();
        tankDrive = new TankDrive(tankDriveIO);

        superStructure = new SuperStructure(shooter, intake);
        setupCommands();
    }

    private void setupCommands() {
        tankDrive.setDefaultCommand(tankDrive.drive(
            () -> driver.getRightX() * 0.5,
            () -> driver.getLeftY(),
            () -> driver.getUseSlowGear(),
            () -> driver.getUseFastGear()));

        operator.lb().onTrue(Commands.runOnce(() -> superStructure.setWantedState(SuperStructureWantedState.INTAKING), superStructure))
                    .onFalse(Commands.runOnce(() -> superStructure.setWantedState(SuperStructureWantedState.IDLE), superStructure));

        operator.rb().onTrue(Commands.runOnce(() -> superStructure.setWantedState(SuperStructureWantedState.SCORING), superStructure))
                .onFalse(Commands.runOnce(() -> superStructure.setWantedState(SuperStructureWantedState.IDLE), superStructure));

        operator.rb().and(operator.lb()).onTrue(Commands.runOnce(() -> superStructure.setWantedState(SuperStructureWantedState.SCORING_AND_INTAKING), superStructure))
                                        .onFalse(Commands.runOnce(() -> superStructure.setWantedState(SuperStructureWantedState.IDLE), superStructure));

        operator.a().onTrue(Commands.runOnce(() -> superStructure.setWantedState(SuperStructureWantedState.OFF), superStructure));
    }
}
