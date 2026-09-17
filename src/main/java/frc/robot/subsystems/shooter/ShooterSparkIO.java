package frc.robot.subsystems.shooter;

import static edu.wpi.first.units.Units.RPM;
import static frc.robot.subsystems.shooter.ShooterConstants.*;


import edu.wpi.first.units.measure.AngularVelocity;
import frc.lib.motors.rev.SparkFlexMotor;
import frc.lib.motors.rev.SparkMaxMotor;

public class ShooterSparkIO implements ShooterIO {
    private final SparkMaxMotor backspin = new SparkMaxMotor(kBackspinID, "Backspin");
    private final SparkMaxMotor conveyor = new SparkMaxMotor(kConveyorCanID, "Conveyor");
    private final SparkFlexMotor flywheel = new SparkFlexMotor(kFlywheelCanID, "Flywheel");

    public ShooterSparkIO() {
        flywheel.setInverted(kFlywheelInverted);
        flywheel.setIdleMode(kFlywheelIdleMode);
        flywheel.setCurrentLimit(kFlywheelMaxCurrent);
        flywheel.setClosedLoopControlConstants(kFlywheelConsts);
        flywheel.burnFlash();

        backspin.setInverted(kBackspinInverted);
        backspin.setIdleMode(kBackspinIdleMode);
        backspin.setCurrentLimit(kBackspinMaxCurrent);
        backspin.setClosedLoopControlConstants(kBackspinConsts);
        backspin.burnFlash();

        conveyor.setInverted(kConveyorInverted);
        conveyor.setIdleMode(kConveyorIdleMode);
        conveyor.setCurrentLimit(kConveyorMaxCurrent);
        conveyor.setClosedLoopControlConstants(kConveyorConsts);
        conveyor.burnFlash();
    }

    @Override
    public void setDesiredFlywheelRPM(AngularVelocity rpm) {
        // flywheel.setSetpoint(rpm.in(RPM), ControlType.kVelocity);
        flywheel.setSpeed(rpm.in(RPM));
    }

    @Override
    public void setDesiredConveyorRPM(AngularVelocity rpm) {
        // conveyor.setSetpoint(rpm.in(RPM), ControlType.kVelocity);
        conveyor.setSpeed(rpm.in(RPM));
    }

    @Override
    public void setDesiredBackspinRPM(AngularVelocity rpm) {
        // backspin.setSetpoint(rpm.in(RPM), ControlType.kVelocity);
        backspin.setSpeed(rpm.in(RPM));
    }

    @Override
    public void updateInputs(ShooterInputsAutoLogged inputs) {
        inputs.flywheelAtSetpoint = flywheel.atSetpoint();
        inputs.backspinAtSetpoint = backspin.atSetpoint();
        inputs.conveyorAtSetpoint = conveyor.atSetpoint();
        inputs.currentFlyheelRPM = RPM.of(flywheel.getRPM());
        inputs.currentBackspinRPM = RPM.of(backspin.getRPM());
        inputs.currentConveyorSpeed = RPM.of(conveyor.getRPM());
    }
}
