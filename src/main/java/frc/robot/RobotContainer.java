package frc.robot;

import frc.lib.motors.joysticks.XboxDriver;
import frc.lib.motors.joysticks.XboxOperator;
import frc.robot.subsystems.shooter.Shooter;
import frc.robot.subsystems.shooter.ShooterSparkIO;

class RobotContainer {
    private final XboxDriver driver;
    private final XboxOperator operator;
    
    private final Shooter shooter;
    private final ShooterSparkIO shooterIO;

    public RobotContainer() {
        driver = new XboxDriver();
        operator = new XboxOperator();
        
        shooterIO = new ShooterSparkIO();
        shooter = new Shooter(shooterIO);
    }


    public Shooter getShooterInstance() {
        return shooter;
    }
}
