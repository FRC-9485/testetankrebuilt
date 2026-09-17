package frc.lib.joysticks;

import edu.wpi.first.wpilibj2.command.button.Trigger;

public interface OperatorJoystick {
    public Trigger a();
    public Trigger b();
    public Trigger x();
    public Trigger y();

    public Trigger rb();
    public Trigger lb();
}
