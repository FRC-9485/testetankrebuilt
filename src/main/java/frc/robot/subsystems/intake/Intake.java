package frc.robot.subsystems.intake;

import static edu.wpi.first.units.Units.RPM;
import static frc.robot.subsystems.intake.IntakeConstants.*;

import org.littletonrobotics.junction.Logger;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Intake extends SubsystemBase{

    private final IntakeIO io;
    private final IntakeInputsAutoLogged IntakeInputs;

    private WantedState wantedState = WantedState.IDLE;
    private SystemState systemState = SystemState.IDLE;

    public Intake(IntakeIO io){
        this.io = io;
        this.IntakeInputs = new IntakeInputsAutoLogged();
    }

    @Override
    public void periodic() {
        synchronized (IntakeInputs) {
            io.updateInputs(IntakeInputs);
            this.systemState = handleTransition();

            this.applyState(systemState);

            Logger.recordOutput(kLogPath + "WantedState", wantedState);
            Logger.recordOutput(kLogPath + "systemState", systemState);
        }
    }

    public void applyState(SystemState state){
        switch (state) {
            case IDLE:
                io.setPivotSetpoint(kPivotUpSetpoint);
                io.setRollerRPM(RPM.of(0));
                break;

            case COLLECTING:
                io.setPivotSetpoint(kPivotDownSetpoint);
                io.setRollerRPM(RPM.of(0));
                break;

            case EJECTING:
                io.setPivotSetpoint(kPivotDownSetpoint);
                io.setRollerRPM(RPM.of(0));
                break;
        }
    }

    public enum WantedState{
        IDLE,
        EJECTING,
        COLLECTING
    }

    public enum SystemState{
        IDLE,
        EJECTING,
        COLLECTING
    }

    public SystemState handleTransition(){
        return SystemState.valueOf(wantedState.name());
    }
}
