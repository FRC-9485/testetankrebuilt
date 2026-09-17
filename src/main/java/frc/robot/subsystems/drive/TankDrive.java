package frc.robot.subsystems.drive;


import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import static frc.robot.subsystems.drive.TankDriveConstants.*;

import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;

public class TankDrive extends SubsystemBase {
    private final TankDriveIO io;
    private final TankIOinputsAutoLogged inputs;

    // private final SparkMaxMotor rightFollower = new SparkMaxMotor(kRightFollower, "Right Up Motor");
    // private final SparkMaxMotor leftFollower = new SparkMaxMotor(kLeftFollower, "Left Up Motor");
    // private final SparkMaxMotor rightLead = new SparkMaxMotor(kRightLead, "Right Down Motor");
    // private final SparkMaxMotor leftLead = new SparkMaxMotor(kLeftLead, "Left Down Motor");

    // private final DifferentialDrive differentialDrive;

    public TankDrive(TankDriveIO io) {
        this.io = io;
        inputs = new TankIOinputsAutoLogged();
    }

    @Override
    public void periodic() {
        synchronized (inputs) {
            io.updateInputs(inputs);
        }
    }

    public Command drive(DoubleSupplier leftY, DoubleSupplier rightX, BooleanSupplier useSlowGear, BooleanSupplier useFastGear) {
        return run(() -> {
            double totalY = leftY.getAsDouble();
            double totalX = rightX.getAsDouble();

            if ((useSlowGear.getAsBoolean() && useFastGear.getAsBoolean()) || (!useSlowGear.getAsBoolean() && !useFastGear.getAsBoolean())) {
                totalX *= kNormalGearRatio;
                totalY *= kNormalGearRatio;
            } else if (useSlowGear.getAsBoolean()) {
                totalX *= kSlowGearRatio;
                totalY *= kSlowGearRatio;
            } else if (useFastGear.getAsBoolean()) {
                totalX *= kFastGearRatio;
                totalY *= kFastGearRatio;
            }

            io.driveRobot(totalY, totalX);
        });
    }

    public Command stop() {
        return run(() -> {
            io.driveRobot(0, 0);
        });
    }
}
