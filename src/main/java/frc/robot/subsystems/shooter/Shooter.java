package frc.robot.subsystems.shooter;

import static edu.wpi.first.units.Units.RPM;
import static frc.robot.subsystems.shooter.ShooterConstants.*;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {
    private final ShooterIO io;
    private final ShooterInputsAutoLogged inputs;

    private ShooterWantedState wantedState = ShooterWantedState.IDLE;
    private SystemState currentState = SystemState.IDLE;

    public Shooter(ShooterIO io) {
        this.io = io;
        inputs = new ShooterInputsAutoLogged();
    }

    public enum ShooterWantedState {
        IDLE,
        SHOOTING
    }

    private enum SystemState {
        IDLE,
        ACCELERATING_SHOOTER,
        SHOOTING
    }

    @Override
    public void periodic() {
        synchronized (inputs) {
            io.updateInputs(inputs);
            currentState = handleStateTransition();
            applyState();

            Logger.recordOutput(kLogPath + "Wanted State", wantedState);
            Logger.recordOutput(kLogPath + "Current System State", currentState);
        }
    }

    public void setWantedState(ShooterWantedState state) {
        wantedState = state;
    }

    private void applyState() {
        switch (currentState) {
            case ACCELERATING_SHOOTER:
                io.setDesiredBackspinRPM(kBackSpinRPM);
                io.setDesiredFlywheelRPM(kFlywheelRPM);
                io.setDesiredConveyorSpeed(kConveyorSpeed);
                break;

            case SHOOTING:
                io.setDesiredBackspinRPM(kBackSpinRPM);
                io.setDesiredFlywheelRPM(kFlywheelRPM);
                io.setDesiredConveyorSpeed(kConveyorSpeed);
                break;

            case IDLE:
                io.setDesiredFlywheelRPM(RPM.of(0));
                io.setDesiredConveyorSpeed(0);
                io.setDesiredBackspinRPM(RPM.of(0));
                break;

            default:
                io.setDesiredFlywheelRPM(RPM.of(0));
                io.setDesiredConveyorSpeed(0);
                io.setDesiredBackspinRPM(RPM.of(0));
                break;
        }
    }

    private SystemState handleStateTransition() {
        switch(wantedState) {
            case SHOOTING:
                if (!inputs.flywheelAtSetpoint || !inputs.backspinAtSetpoint) return SystemState.ACCELERATING_SHOOTER;
                return SystemState.SHOOTING;

            case IDLE:
                return SystemState.IDLE;

            default:
                return SystemState.IDLE;
        }
    }
}
