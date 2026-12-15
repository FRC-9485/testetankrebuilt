package frc.robot.subsystems.shooter;

import static edu.wpi.first.units.Units.RPM;

import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.units.measure.AngularVelocity;
import frc.lib.utils.TunableControls.ControlConstants;

public class ShooterConstants {
    public static final String kLogPath = "Subsystems/Shooter/";

    public static final int kFlywheelCanID = 6;
    public static final int kFlywheelMaxCurrent = 40;
    public static final boolean kFlywheelInverted = false;
    public static final IdleMode kFlywheelIdleMode = IdleMode.kBrake;
    public static final AngularVelocity kFlywheelRPM = RPM.of(3900);

    public static final int kBackSpinCanID = 15;
    public static final int kBackSpinMaxCurrent = 40;
    public static final boolean kBackSpinInverted = false;
    public static final IdleMode kBackSpinIdleMode = IdleMode.kBrake;
    public static final AngularVelocity kBackSpinRPM = RPM.of(3900);

    public static final int kConveyorCanID = 5;
    public static final int kConveyorMaxCurrent = 40;
    public static final boolean kConveyorInverted = true;
    public static final IdleMode kConveyorIdleMode = IdleMode.kBrake;
    public static final double kConveyorSpeed = 0.7;

    public static final ControlConstants kFlywheelConsts = new ControlConstants()
        .withPID(0.0008, 0.00000023, 0.3)
        .withPhysical(0, 0)
        .withFeedforward(0, 0);

    public static final ControlConstants kBackSpinConsts = new ControlConstants()
        .withPID(0.00187, 0.000002, 0)
        .withPhysical(0, 0)
        .withFeedforward(0, 0);
}
