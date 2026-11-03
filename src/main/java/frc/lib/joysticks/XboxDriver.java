package frc.lib.joysticks;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.XboxController;

public class XboxDriver implements DriverJoystick {
    private final int kControllerID = 0;
    private final double kControllerDeadband = 0.1;

    private final XboxController controller;

    public XboxDriver() {
        controller = new XboxController(kControllerID);
    }

    @Override
    public double getLeftY() {
        return MathUtil.applyDeadband(controller.getLeftY(), kControllerDeadband);
    }

    @Override
    public double getLeftX() {
        return MathUtil.applyDeadband(controller.getLeftX(), kControllerDeadband);
    }

    @Override
    public double getRightY() {
        return MathUtil.applyDeadband(controller.getRightY(), kControllerDeadband);
    }

    @Override
    public double getRightX() {
        return MathUtil.applyDeadband(controller.getRightX(), kControllerDeadband);
    }

    @Override
    public boolean getUseFastGear() {
        return controller.getRightBumperButton();
    }

    @Override
    public boolean getUseSlowGear() {
        return controller.getLeftBumperButton();
    }

}
