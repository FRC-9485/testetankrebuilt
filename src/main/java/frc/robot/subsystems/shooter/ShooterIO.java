package frc.robot.subsystems.shooter;

import static edu.wpi.first.units.Units.RPM;
import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.units.measure.AngularVelocity;

public interface ShooterIO {
    @AutoLog
    public static class ShooterInputs {
        public AngularVelocity currentFlyheelRPM = RPM.of(0);
        public AngularVelocity currentBackspinRPM = RPM.of(0);
        public AngularVelocity currentConveyorSpeed = RPM.of(0);
        public boolean flywheelAtSetpoint = false;
        public boolean conveyorAtSetpoint = false;
        public boolean backspinAtSetpoint = false;
    }

    public void setDesiredFlywheelRPM(AngularVelocity rpm);
    public void setDesiredConveyorRPM(AngularVelocity rpm);
    public void setDesiredBackspinRPM(AngularVelocity rpm);

    public void updateInputs(ShooterInputsAutoLogged inputs);
}
