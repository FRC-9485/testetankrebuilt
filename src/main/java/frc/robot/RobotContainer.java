package frc.robot;

import frc.lib.joysticks.XboxDriver;
import frc.lib.joysticks.XboxOperator;
import frc.robot.subsystems.drive.TankDrive;
import frc.robot.subsystems.drive.TankDriveSparkIO;
import frc.robot.subsystems.intake.Intake;
import frc.robot.subsystems.intake.IntakeSparkIO;
import frc.robot.subsystems.shooter.Shooter;
import frc.robot.subsystems.shooter.ShooterSparkIO;

class RobotContainer {
    private final XboxDriver driver;
    private final XboxOperator operator;

    private final Shooter shooter;
    private final ShooterSparkIO shooterIO;

    private final Intake intake;
    private final IntakeSparkIO intakeIO;

    private final TankDrive tankDrive;
    private final TankDriveSparkIO tankDriveIO;

    private static RobotContainer mInstance;

    public static RobotContainer getInstance() {
        if (mInstance == null) mInstance = new RobotContainer();
        return mInstance;
    }

    private RobotContainer() {
        driver = new XboxDriver();
        operator = new XboxOperator();

        shooterIO = new ShooterSparkIO();
        shooter = new Shooter(shooterIO);

        intakeIO = new IntakeSparkIO();
        intake = new Intake(intakeIO);

        tankDriveIO = new TankDriveSparkIO();
        tankDrive = new TankDrive(tankDriveIO);

        setupDefaultCommands();
    }

    public Shooter getShooterInstance() {
        return shooter;
    }

    public Intake getIntakeInstance() {
        return intake;
    }

    public TankDrive getTankDriveInstance() {
        return tankDrive;
    }

    private void setupDefaultCommands() {
        tankDrive.setDefaultCommand(tankDrive.drive(driver.getLeftY(), driver.getRightX(), driver.getUseSlowGear(), driver.getUseFastGear()));
    }
}
