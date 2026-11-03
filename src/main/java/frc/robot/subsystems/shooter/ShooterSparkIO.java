package frc.robot.subsystems.shooter;

import static edu.wpi.first.units.Units.RPM;
import static frc.robot.subsystems.shooter.ShooterConstants.*;


import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.lib.motors.rev.SparkMaxMotor;

public class ShooterSparkIO implements ShooterIO {
    private final SparkMaxMotor conveyor = new SparkMaxMotor(kConveyorCanID, "Conveyor");
    // private final SparkFlexMotor flywheel = new SparkFlexMotor(kFlywheelCanID, "Flywheel");

    public ShooterSparkIO() {
        // // flywheel.setInverted(kFlywheelInverted);
        // // flywheel.setIdleMode(kFlywheelIdleMode);
        // // flywheel.setCurrentLimit(kFlywheelMaxCurrent);
        // // flywheel.setClosedLoopControlConstants(kFlywheelConsts);
        // flywheel.burnFlash();

        conveyor.setInverted(kConveyorInverted);
        conveyor.setIdleMode(kConveyorIdleMode);
        conveyor.setCurrentLimit(kConveyorMaxCurrent);
        conveyor.burnFlash();

        // SmartDashboard.putData(kFlywheelConsts.getPIDController());
    }

    @Override
    public void setDesiredFlywheelRPM(AngularVelocity rpm) {
        // flywheel.setSetpoint(rpm.in(RPM), ControlType.kVelocity);
    }

    @Override
    public void setDesiredConveyorSpeed(double speed) {
        conveyor.setSpeed(speed);
    }

    @Override
    public void updateInputs(ShooterInputsAutoLogged inputs) {
        // inputs.currentFlyheelRPM = RPM.of(flywheel.getRPM());
        inputs.currentConveyorSpeed = RPM.of(conveyor.getRPM());

        if (Math.abs(inputs.currentFlyheelRPM.in(RPM) - kFlywheelRPM.in(RPM)) < 30) inputs.flywheelAtSetpoint = true;
        else inputs.flywheelAtSetpoint = false;

        SmartDashboard.putBoolean("ta no setpoint", inputs.flywheelAtSetpoint);
        SmartDashboard.putNumber("rpm", inputs.currentFlyheelRPM.in(RPM));
    }
}
