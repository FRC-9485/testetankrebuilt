package frc.robot.subsystems.drive;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;

import static edu.wpi.first.units.Units.RPM;
import static frc.robot.subsystems.drive.TankDriveConstants.*;
import frc.lib.motors.rev.SparkMaxMotor;

public class TankDriveIOSparkMax implements TankDriveIO{

    private final SparkMaxMotor rightFollower = new SparkMaxMotor(kRightFollower, "Right Up Motor");
    private final SparkMaxMotor leftFollower = new SparkMaxMotor(kLeftFollower, "Left Up Motor");
    private final SparkMaxMotor rightLead = new SparkMaxMotor(kRightLead, "Right Down Motor");
    private final SparkMaxMotor leftLead = new SparkMaxMotor(kLeftLead, "Left Down Motor");

    private final DifferentialDrive differentialDrive;

    public TankDriveIOSparkMax(){
        this.leftLead.setInverted(leftIsInverted);
        this.leftLead.setCurrentLimit(kCurrentLimit);
        this.leftLead.burnFlash();

        this.leftFollower.setInverted(leftIsInverted);
        this.leftFollower.setCurrentLimit(kCurrentLimit);
        this.leftFollower.burnFlash();

        this.rightLead.setInverted(rightIsInverted);
        this.rightLead.setCurrentLimit(kCurrentLimit);
        this.rightLead.burnFlash();

        this.rightFollower.setInverted(rightIsInverted);
        this.rightFollower.setCurrentLimit(kCurrentLimit);
        this.rightFollower.burnFlash();

        differentialDrive = new DifferentialDrive(leftLead.getSpark(), rightLead.getSpark());
    }

    @Override
    public void driveRobot(double runSpeed, double rotationSpeed) {
        this.differentialDrive.tankDrive(runSpeed, rotationSpeed);
    }

    @Override
    public void updateInputs(TankIOinputsAutoLogged inputs) {
        inputs.leftUp = RPM.of(leftLead.getRPM());
        inputs.leftDown = RPM.of(leftFollower.getRPM());
        inputs.rightUp = RPM.of(rightLead.getRPM());
        inputs.rightDown = RPM.of(rightFollower.getRPM());
    }
}
