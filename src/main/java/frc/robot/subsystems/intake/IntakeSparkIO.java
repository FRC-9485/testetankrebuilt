package frc.robot.subsystems.intake;

import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.RPM;
import static frc.robot.subsystems.intake.IntakeConstants.*;

import com.revrobotics.spark.SparkBase.ControlType;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import frc.lib.motors.rev.SparkMaxMotor;
import frc.lib.motors.rev.SparkIO.Motor;

public class IntakeSparkIO implements IntakeIO {
    private SparkMaxMotor pivot = new SparkMaxMotor(kPivotID, "Pivot");
    private SparkMaxMotor roller = new SparkMaxMotor(kRollerID, "Roller");

    public IntakeSparkIO() {
        pivot.resetConfigToDefault(Motor.NEO_1);
        pivot.setInverted(kPivotInverted);
        pivot.setIdleMode(kPivotIdleMode);
        pivot.setCurrentLimit(kPivotMaxCurrent);
        pivot.setForwardSoftLimit(kPivotUpSetpoint.in(Degrees));
        pivot.setReverseSoftLimit(kPivotDownSetpoint.in(Degrees));
        pivot.setClosedLoopControlConstants(kPivotConstants);
        pivot.burnFlash();

        roller.resetConfigToDefault(Motor.NEO_1);
        roller.setInverted(kRollerInverted);
        roller.setIdleMode(kRollerIdleMode);
        roller.setCurrentLimit(kRollerMaxCurrent);
        roller.burnFlash();
    }

    @Override
    public void setPivotSetpoint(Angle angle) {
        pivot.setSetpoint(angle.in(Degrees), ControlType.kPosition);
    }

    @Override
    public void setRollerRPM(AngularVelocity rpm) {
        // roller.setSetpoint(rpm.in(RPM), ControlType.kVelocity);
        roller.setSpeed(kRollerRPM.in(RPM));
    }

    @Override
    public void updateInputs(IntakeInputsAutoLogged inputs) {
        inputs.pivotAtSetpoint = pivot.atSetpoint();
        inputs.pivotAtUpSetpoint = pivot.getPosition() == kPivotUpSetpoint.in(Degrees);
        inputs.pivotAtDownSetpoint = pivot.getPosition() == kPivotDownSetpoint.in(Degrees);
        inputs.currentRollerRPM = RPM.of(pivot.getRPM());
        inputs.currentPivotDegreees = Degrees.of(pivot.getPosition());
    }

}
