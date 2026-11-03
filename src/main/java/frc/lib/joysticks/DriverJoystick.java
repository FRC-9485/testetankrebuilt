package frc.lib.joysticks;

public interface DriverJoystick {
    public double getLeftY();
    public double getRightX();
    public double getRightY();
    public double getLeftX();

    public boolean getUseFastGear();
    public boolean getUseSlowGear();
}
