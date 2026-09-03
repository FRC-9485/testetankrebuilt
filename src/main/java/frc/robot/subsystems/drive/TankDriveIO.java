package frc.robot.subsystems.drive;

import static edu.wpi.first.units.Units.RPM;

import org.littletonrobotics.junction.AutoLog;

import edu.wpi.first.units.measure.AngularVelocity;

public interface TankDriveIO {
    @AutoLog
    public class TankIOinputs{
        public AngularVelocity leftUp = RPM.of(0);
        public AngularVelocity rightUp = RPM.of(0);
        public AngularVelocity rightDown = RPM.of(0);
        public AngularVelocity leftDown = RPM.of(0);
    }

    public void driveRobot(double runSpeed, double rotationSpeed);

    public void updateInputs(TankIOinputsAutoLogged inputs);
}
