package frc.robot.subsystems.drive;

import static edu.wpi.first.units.Units.RPM;
import static frc.robot.subsystems.drive.TankDriveConstants.*;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import frc.lib.motors.rev.SparkMaxBrushed;
import frc.lib.motors.rev.SparkIO.Motor;

public class TankDriveSparkIO implements TankDriveIO{
    private final SparkMaxBrushed rightLead = new SparkMaxBrushed(kRightLead, "Right Down Motor");
    private final SparkMaxBrushed rightFollower = new SparkMaxBrushed(kRightFollower, "Right Up Motor");
    private final SparkMaxBrushed leftLead = new SparkMaxBrushed(kLeftLead, "Left Down Motor");
    private final SparkMaxBrushed leftFollower = new SparkMaxBrushed(kLeftFollower, "Left Up Motor");

    private final DifferentialDrive differentialDrive;

    public TankDriveSparkIO(){
        this.leftLead.resetConfigToDefault(Motor.NEO_1);
        this.leftLead.setInverted(false);
        this.leftLead.setCurrentLimit(kCurrentLimit);
        this.leftLead.followMotor(0);
        this.leftLead.burnFlash();

        this.leftFollower.resetConfigToDefault(Motor.NEO_1);
        this.leftFollower.followMotor(kLeftLead);
        this.leftFollower.setInverted(true);
        this.leftFollower.setCurrentLimit(kCurrentLimit);
        this.leftFollower.burnFlash();

        this.rightLead.resetConfigToDefault(Motor.NEO_1);
        this.rightLead.setInverted(false);
        this.rightLead.setCurrentLimit(kCurrentLimit);
        this.rightLead.burnFlash();

        this.rightFollower.resetConfigToDefault(Motor.NEO_1);
        this.rightFollower.followMotor(kRightLead);
        this.rightFollower.setInverted(true);
        this.rightFollower.setCurrentLimit(kCurrentLimit);
        this.rightFollower.burnFlash();

        differentialDrive = new DifferentialDrive(leftLead.getSpark(), rightLead.getSpark());
    }

    @Override
    public void driveRobot(double driveSpeed, double rotationSpeed) {
        differentialDrive.arcadeDrive(driveSpeed, rotationSpeed);;    }

    @Override
    public void updateInputs(TankIOinputsAutoLogged inputs) {
        inputs.leftUp = RPM.of(leftLead.getRPM());
        inputs.leftDown = RPM.of(leftFollower.getRPM());
        inputs.rightUp = RPM.of(rightLead.getRPM());
        inputs.rightDown = RPM.of(rightFollower.getRPM());
    }
}
