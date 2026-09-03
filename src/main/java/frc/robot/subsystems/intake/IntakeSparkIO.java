package frc.robot.subsystems.intake;

import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.RPM;
import static frc.robot.subsystems.intake.IntakeConstants.*;

import com.revrobotics.spark.SparkBase.ControlType;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import frc.lib.motors.rev.SparkMaxMotor;

public class IntakeSparkIO implements IntakeIO {
    private SparkMaxMotor pivot = new SparkMaxMotor(kPivotID, "Pivot");
    private SparkMaxMotor roller = new SparkMaxMotor(kRollerID, "Roller");

    public IntakeSparkIO() {
        pivot.setInverted(kPivotInverted);
        pivot.setIdleMode(kPivotIdleMode);
        pivot.setCurrentLimit(kPivotMaxCurrent);
        pivot.setForwardSoftLimit(kPivotUpSetpoint.in(Degrees));
        pivot.setReverseSoftLimit(kPivotDownSetpoint.in(Degrees));
        pivot.setClosedLoopControlConstants(kPivotConstants);
        pivot.burnFlash();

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
        roller.setSetpoint(rpm.in(RPM), ControlType.kVelocity);
    }

    @Override
    public void updateInputs(IntakeInputsAutoLogged inputs) {
        inputs.pivotAtSetpoint = pivot.atSetpoint();
        inputs.currentRollerRPM = RPM.of(pivot.getRPM());
        inputs.currentPivotDegreees = Degrees.of(pivot.getPosition());
    }

}
