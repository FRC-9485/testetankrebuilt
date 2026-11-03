package frc.robot.subsystems.intake;

import static edu.wpi.first.units.Units.Degrees;
import static edu.wpi.first.units.Units.RPM;
import static frc.robot.subsystems.intake.IntakeConstants.*;

import org.littletonrobotics.junction.Logger;


import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase{
    private final IntakeIO io;
    private final IntakeInputsAutoLogged inputs;

    private SystemState systemState = SystemState.IDLE;
    private IntakeWantedState wantedState = IntakeWantedState.IDLE;

    public Intake(IntakeIO io){
        this.io = io;
        this.inputs = new IntakeInputsAutoLogged();
    }

    @Override
    public void periodic() {
        synchronized (inputs) {
            io.updateInputs(inputs);
            System.out.println("intake encoder: " + io.getDeegres());
            systemState = handleTransition();
            applyState(systemState);

            Logger.recordOutput(kLogPath + "WantedState", wantedState);
            Logger.recordOutput(kLogPath + "systemState", systemState);
        }
    }

    public enum IntakeWantedState {
        IDLE,
        RAISED,
        EJECTING,
        COLLECTING
    }

    public enum SystemState {
        IDLE,
        RAISING_PIVOT,
        DROPING_PIVOT,
        EJECTING,
        COLLECTING
    }

    public void setWantedState(IntakeWantedState state) {
        wantedState = state;
    }

    private void applyState(SystemState state){
        switch (state) {
            case IDLE:
                io.setPivotSetpoint(Degrees.of(io.getDeegres()));
                io.setRollerRPM(RPM.of(0));
                break;

            case DROPING_PIVOT:
                io.setPivotSetpoint(kPivotDownSetpoint);
                break;

            case COLLECTING:
                io.setPivotSetpoint(kPivotDownSetpoint);
                io.setRollerRPM(kRollerRPM);
                break;

            case EJECTING:
                io.setRollerRPM(kRollerRPM.times(-1.0));
                break;

            case RAISING_PIVOT:
                io.setPivotSetpoint(kPivotUpSetpoint);
                break;
        }
    }

    private SystemState handleTransition() {
        switch (wantedState) {
            case COLLECTING:
                if (!inputs.pivotAtDownSetpoint) return SystemState.DROPING_PIVOT;
                return SystemState.COLLECTING;

            case EJECTING:
                if (!inputs.pivotAtDownSetpoint) return SystemState.DROPING_PIVOT;
                return SystemState.EJECTING;

            case RAISED:
                if (!inputs.pivotAtUpSetpoint) return SystemState.RAISING_PIVOT;
                return SystemState.IDLE;

            case IDLE:
                return SystemState.IDLE;

            default:
                return SystemState.IDLE;
        }
    }
}
