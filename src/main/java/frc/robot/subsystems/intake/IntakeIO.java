package frc.robot.subsystems.intake;

import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.RPM;

import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;

public interface IntakeIO {
    @AutoLog
    public class IntakeInputs {
        public boolean pivotAtSetpoint = false;
        public boolean pivotAtUpSetpoint = false;
        public boolean pivotAtDownSetpoint = false;
        public Angle currentPivotDegreees = Degrees.of(0);
        public AngularVelocity currentRollerRPM = RPM.of(0);
    }

    public void setPivotSetpoint(Angle angle);
    public void setRollerRPM(AngularVelocity rpm);

    public double getDeegres();

    public void updateInputs(IntakeInputsAutoLogged inputs);
}
