package frc.robot.subsystems.shooter;

import static edu.wpi.first.units.Units.RPM;

import edu.wpi.first.units.measure.AngularVelocity;
import frc.lib.utils.TunableControls.ControlConstants;

public class ShooterConstants {
    public static final int kShotCanID = 0;
    public static final int kConveyorCanID = 0;
    public static final AngularVelocity kShooterRPM = RPM.of(3000);
    public static final AngularVelocity kConveyorRPM = RPM.of(3000);
    public static final String kLogPath = "Subsystems/Shooter/";

    public static final ControlConstants kShotConsts = new ControlConstants()
        .withPID(0, 0, 0)
        .withFeedforward(0, 0)
        .withFeedforward(0, 0);

    public static final ControlConstants kConveyorConsts = new ControlConstants()
        .withPID(0, 0, 0)
        .withFeedforward(0, 0)
        .withFeedforward(0, 0);
}
