package frc.robot.subsystems.shooter;

import static edu.wpi.first.units.Units.RPM;
import static frc.robot.subsystems.shooter.ShooterConstants.*;

import com.revrobotics.spark.SparkBase.ControlType;

import edu.wpi.first.units.measure.AngularVelocity;
import frc.lib.motors.rev.SparkFlexMotor;
import frc.lib.motors.rev.SparkMaxMotor;

public class ShooterSparkIO implements ShooterIO {
    private final SparkFlexMotor shooter = new SparkFlexMotor(kShotCanID, "Shooter");
    private final SparkMaxMotor conveyor = new SparkMaxMotor(kConveyorCanID, "Conveyor");

    public ShooterSparkIO() {
        shooter.setClosedLoopControlConstants(kShotConsts);
        conveyor.setClosedLoopControlConstants(kConveyorConsts);
    }

    @Override
    public void setDesiredShotRPM(AngularVelocity rpm) {
        shooter.setSetpoint(rpm.in(RPM), ControlType.kVelocity);
    }

    @Override
    public void setDesiredConveyorRPM(AngularVelocity rpm) {
        conveyor.setSetpoint(rpm.in(RPM), ControlType.kVelocity);
    }

    @Override
    public void updateInputs(ShooterInputsAutoLogged inputs) {
        inputs.shotAtSetpoint = shooter.atSetpoint();
        inputs.conveyorAtSetpoint = conveyor.atSetpoint();
        inputs.currentShotRPM = RPM.of(shooter.getRPM());
        inputs.currentConveyorSpeed = RPM.of(conveyor.getRPM());
    }
}
