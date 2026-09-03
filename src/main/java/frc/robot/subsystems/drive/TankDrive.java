package frc.robot.subsystems.drive;

import static frc.robot.subsystems.drive.TankDriveConstants.kFastGearRatio;
import static frc.robot.subsystems.drive.TankDriveConstants.kNormalGearRatio;
import static frc.robot.subsystems.drive.TankDriveConstants.kSlowGearRatio;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class TankDrive extends SubsystemBase {
    private final TankDriveIO io;
    private final TankIOinputsAutoLogged inputs;

    public TankDrive(TankDriveIO io) {
        this.io = io;
        inputs = new TankIOinputsAutoLogged();
    }

    @Override
    public void periodic() {
        io.updateInputs(inputs);
    }

    public Command drive(double leftY, double rightX, boolean useSlowGear, boolean useFastGear) {
        return run(() -> {
            double totalY = leftY;
            double totalX = rightX;

            if (useSlowGear && useFastGear || !useSlowGear && !useFastGear) {
                totalX *= kNormalGearRatio;
                totalY *= kNormalGearRatio;
            } else if (useSlowGear) {
                totalX *= kSlowGearRatio;
                totalY *= kSlowGearRatio;
            } else if (useFastGear) {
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
