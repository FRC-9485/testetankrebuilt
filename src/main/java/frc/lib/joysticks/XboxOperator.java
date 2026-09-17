package frc.lib.joysticks;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

public class XboxOperator implements OperatorJoystick {
    private final int kControllerID = 1;
    // private final double kControllerDeadband = 0.1;

    private final XboxController controller;

    public XboxOperator() {
        controller = new XboxController(kControllerID);
    }

    @Override
    public Trigger a() {
        return new Trigger(() -> controller.getAButton());
    }

    @Override
    public Trigger b() {
        return new Trigger(() -> controller.getBButton());
    }

    @Override
    public Trigger x() {
        return new Trigger(() -> controller.getXButton());
    }

    @Override
    public Trigger y() {
        return new Trigger(() -> controller.getYButton());
    }

    @Override
    public Trigger rb() {
        return new Trigger(() -> controller.getRightBumperButton());
    }

    @Override
    public Trigger lb() {
        return new Trigger(() -> controller.getLeftBumperButton());
    }
}
