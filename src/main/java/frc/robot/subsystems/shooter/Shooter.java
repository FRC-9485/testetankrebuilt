package frc.robot.subsystems.shooter;

import static edu.wpi.first.units.Units.RPM;
import static frc.robot.subsystems.shooter.ShooterConstants.*;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {
    private final ShooterIO io;
    private final ShooterInputsAutoLogged inputs;

    private WantedState wantedState;
    private SystemState currentState;

    public Shooter(ShooterIO io) {
        this.io = io;
        inputs = new ShooterInputsAutoLogged();
    }

    public enum WantedState {
        IDLE,
        SHOOTING
    }

    private enum SystemState {
        IDLE,
        ACCELERATING_SHOOTER,
        ACCELERATING_CONVEYOR,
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

    public void setWantedState(WantedState state) {
        wantedState = state;
    }

    private void applyState() {
        switch (currentState) {
            case ACCELERATING_SHOOTER:
                io.setDesiredConveyorRPM(kShooterRPM);
                break;
        
            case ACCELERATING_CONVEYOR:
                io.setDesiredConveyorRPM(kConveyorRPM);
                break;

            case SHOOTING:
                io.setDesiredConveyorRPM(kShooterRPM);
                io.setDesiredConveyorRPM(kConveyorRPM);
                break;

            case IDLE:
                io.setDesiredShotRPM(RPM.of(0));
                io.setDesiredConveyorRPM(RPM.of(0));
                break;

            default:
                io.setDesiredShotRPM(RPM.of(0));
                io.setDesiredConveyorRPM(RPM.of(0));
                break;
        }
    }

    private SystemState handleStateTransition() {
        switch(wantedState) {
            case SHOOTING:
                if (!inputs.shotAtSetpoint) return SystemState.ACCELERATING_SHOOTER;
                if (!inputs.conveyorAtSetpoint) return SystemState.ACCELERATING_CONVEYOR;
                return SystemState.SHOOTING;

            case IDLE:
                return SystemState.IDLE;

            default:
                return SystemState.IDLE;
        }
    }
}
