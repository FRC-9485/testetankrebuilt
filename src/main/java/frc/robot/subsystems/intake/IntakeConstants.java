package frc.robot.subsystems.intake;

import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.RPM;

import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import frc.lib.utils.TunableControls.ControlConstants;

public class IntakeConstants {
    public static final String kLogPath = "Subsystems/Intake/";

    public static final int kPivotID = 8;
    public static final int kPivotMaxCurrent = 40;
    public static final boolean kPivotInverted = false;
    public static final IdleMode kPivotIdleMode = IdleMode.kBrake;
    public static final Angle kPivotUpSetpoint = Degrees.of(-8.38);
    public static final Angle kPivotDownSetpoint = Degrees.of(-1.3);

    public static final int kRollerID = 9;
    public static final int kRollerMaxCurrent = 30;
    public static final boolean kRollerInverted = false;
    public static final IdleMode kRollerIdleMode = IdleMode.kBrake;
    public static final AngularVelocity kRollerRPM = RPM.of(0.8);

    public static final ControlConstants kPivotConstants = new ControlConstants()
        .withPID(0.03, 0, 0)
        .withFeedforward(0, 0)
        .withPhysical(0, 0);
}
