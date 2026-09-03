package frc.robot.subsystems.shooter;

import static edu.wpi.first.units.Units.RPM;

import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.units.measure.AngularVelocity;
import frc.lib.utils.TunableControls.ControlConstants;

public class ShooterConstants {
    public static final String kLogPath = "Subsystems/Shooter/";
    
    public static final int kFlywheelCanID = 0;
    public static final int kFlywheelMaxCurrent = 40;
    public static final boolean kFlywheelInverted = false;
    public static final IdleMode kFlywheelIdleMode = IdleMode.kBrake;
    public static final AngularVelocity kFlywheelRPM = RPM.of(3000);
    
    public static final int kBackspinID = 0;
    public static final int kBackspinMaxCurrent = 40;
    public static final boolean kBackspinInverted = true;
    public static final IdleMode kBackspinIdleMode = IdleMode.kBrake;
    public static final AngularVelocity kBackspinRPM = RPM.of(3000);
    
    public static final int kConveyorCanID = 0;
    public static final int kConveyorMaxCurrent = 40;
    public static final boolean kConveyorInverted = false;
    public static final IdleMode kConveyorIdleMode = IdleMode.kBrake;
    public static final AngularVelocity kConveyorRPM = RPM.of(3000);

    public static final ControlConstants kFlywheelConsts = new ControlConstants()
        .withPID(0, 0, 0)
        .withFeedforward(0, 0)
        .withFeedforward(0, 0);

    public static final ControlConstants kConveyorConsts = new ControlConstants()
        .withPID(0, 0, 0)
        .withFeedforward(0, 0)
        .withFeedforward(0, 0);

    public static final ControlConstants kBackspinConsts = new ControlConstants()
        .withPID(0, 0, 0)
        .withFeedforward(0, 0)
        .withFeedforward(0, 0);
}
