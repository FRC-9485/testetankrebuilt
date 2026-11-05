package frc.robot.subsystems.shooter;

import static edu.wpi.first.units.Units.RPM;
import static frc.robot.subsystems.shooter.ShooterConstants.*;

import com.revrobotics.spark.SparkBase.ControlType;

import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.lib.motors.rev.SparkFlexMotor;
import frc.lib.motors.rev.SparkMaxMotor;

public class ShooterSparkIO implements ShooterIO {
    private AngularVelocity askedBackspinSetpoint = RPM.of(0);
    private AngularVelocity askedFlywheelSetpoint = RPM.of(0);

    private final SparkMaxMotor backspin = new SparkMaxMotor(kBackSpinCanID, "Backspin");
    private final SparkMaxMotor conveyor = new SparkMaxMotor(kConveyorCanID, "Conveyor");
    private final SparkFlexMotor flywheel = new SparkFlexMotor(kFlywheelCanID, "Flywheel");

    public ShooterSparkIO() {
        flywheel.setInverted(kFlywheelInverted);
        flywheel.setIdleMode(kFlywheelIdleMode);
        flywheel.setCurrentLimit(kFlywheelMaxCurrent);
        flywheel.setClosedLoopControlConstants(kFlywheelConsts);
        flywheel.burnFlash();

        backspin.setInverted(kBackSpinInverted);
        backspin.setIdleMode(kBackSpinIdleMode);
        backspin.setCurrentLimit(kBackSpinMaxCurrent);
        backspin.setClosedLoopControlConstants(kBackSpinConsts);
        backspin.burnFlash();

        conveyor.setInverted(kConveyorInverted);
        conveyor.setIdleMode(kConveyorIdleMode);
        conveyor.setCurrentLimit(kConveyorMaxCurrent);
        conveyor.burnFlash();

    }

    @Override
    public void setDesiredFlywheelRPM(AngularVelocity rpm) {
        askedFlywheelSetpoint = rpm;

        if (rpm.in(RPM) == 0) flywheel.stop();
        else flywheel.setSetpoint(rpm.in(RPM), ControlType.kVelocity);
    }

    @Override
    public void setDesiredBackspinRPM(AngularVelocity rpm) {
        askedBackspinSetpoint = rpm;

        if (rpm.in(RPM) == 0) backspin.stop();
        else backspin.setSetpoint(rpm.in(RPM), ControlType.kVelocity);
    }

    @Override
    public void setDesiredConveyorSpeed(double speed) {
        conveyor.setSpeed(speed);
    }

    @Override
    public void updateInputs(ShooterInputsAutoLogged inputs) {
        inputs.currentFlyheelRPM = RPM.of(flywheel.getRPM());
        inputs.currentBackspinRPM = RPM.of(backspin.getRPM());
        inputs.currentConveyorSpeed = RPM.of(conveyor.getRPM());

        if (Math.abs(inputs.currentFlyheelRPM.in(RPM) - askedFlywheelSetpoint.in(RPM)) < 30) inputs.flywheelAtSetpoint = true;
        else inputs.flywheelAtSetpoint = false;

        if (Math.abs(inputs.currentBackspinRPM.in(RPM) - askedBackspinSetpoint.in(RPM)) < 30) inputs.backspinAtSetpoint = true;
        else inputs.backspinAtSetpoint = false;

        SmartDashboard.putBoolean("ta no setpoint", inputs.flywheelAtSetpoint);
        SmartDashboard.putBoolean("ta no setpoint 2", inputs.backspinAtSetpoint);
        SmartDashboard.putNumber("rpm", inputs.currentFlyheelRPM.in(RPM));
        SmartDashboard.putNumber("rpm 2", inputs.currentBackspinRPM.in(RPM));
    }
}
