package frc.robot.subsystems.shooter;

import static edu.wpi.first.units.Units.RPM;
import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.units.measure.AngularVelocity;

public interface ShooterIO {
    @AutoLog
    public static class ShooterInputs {
        public AngularVelocity currentShotRPM = RPM.of(0);
        public AngularVelocity currentConveyorSpeed = RPM.of(0);
        public boolean shotAtSetpoint = false;
        public boolean conveyorAtSetpoint = false;
    }

    public void setDesiredShotRPM(AngularVelocity rpm);
    public void setDesiredConveyorRPM(AngularVelocity rpm);

    public void updateInputs(ShooterInputsAutoLogged inputs);
}
