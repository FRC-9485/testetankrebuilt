package frc.robot.subsystems.intake;

import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.RPM;
import static frc.robot.subsystems.intake.IntakeConstants.*;

import com.revrobotics.spark.SparkBase.ControlType;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.lib.motors.rev.SparkMaxMotor;
import frc.lib.motors.rev.SparkIO.Motor;
import frc.lib.utils.MathUtils;

public class IntakeSparkIO implements IntakeIO {
    private final SparkMaxMotor pivot = new SparkMaxMotor(kPivotID, "Pivot");
    private final SparkMaxMotor roller = new SparkMaxMotor(kRollerID, "Roller");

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
        roller.setSpeed(rpm.in(RPM));
    }

    @Override
    public void updateInputs(IntakeInputsAutoLogged inputs) {
        inputs.pivotAtUpSetpoint = MathUtils.inRange(pivot.getPosition(),
                                                     kPivotUpSetpoint.in(Degrees) + 0.1,
                                                     kPivotUpSetpoint.in(Degrees) - 0.1);
        inputs.pivotAtDownSetpoint = MathUtils.inRange(pivot.getPosition(),
                                                       kPivotDownSetpoint.in(Degrees) + 0.1,
                                                       kPivotDownSetpoint.in(Degrees) - 0.1);
        inputs.currentRollerRPM = RPM.of(pivot.getRPM());
        inputs.currentPivotDegreees = Degrees.of(pivot.getPosition());

        SmartDashboard.putBoolean("down", inputs.pivotAtDownSetpoint);
        SmartDashboard.putBoolean("up", inputs.pivotAtUpSetpoint);
        SmartDashboard.putNumber("intake encoder", pivot.getPosition());
    }

    @Override
    public double getDeegres(){
        return pivot.getPosition();
    }
}
