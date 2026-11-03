package frc.robot.subsystems;

import frc.robot.subsystems.intake.Intake;
import frc.robot.subsystems.intake.Intake.IntakeWantedState;
import frc.robot.subsystems.shooter.Shooter;
import frc.robot.subsystems.shooter.Shooter.ShooterWantedState;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class SuperStructure extends SubsystemBase {
    private final Intake intake;
    private final Shooter shooter;

    private SuperStructureWantedState wantedState = SuperStructureWantedState.IDLE;
    private SystemState systemState = SystemState.IDLE;

    public SuperStructure(Shooter shooter, Intake intake) {
        this.shooter = shooter;
        this.intake = intake;
    }

    public enum SuperStructureWantedState {
        SCORING,
        INTAKING,
        SCORING_AND_INTAKING,
        IDLE,
        OFF
    }

    public enum SystemState {
        SCORING,
        INTAKING,
        SCORING_AND_INTAKING,
        IDLE,
        OFF
    }

    @Override
    public void periodic() {
        systemState = handleStateTransition();
        applyState();
    }

    public void setWantedState(SuperStructureWantedState wantedState) {
        this.wantedState = wantedState;
    }

    private SystemState handleStateTransition() {
        switch (wantedState) {
            case IDLE:
                return SystemState.IDLE;

            case INTAKING:
                return SystemState.INTAKING;

            case SCORING:
                return SystemState.SCORING;

            case SCORING_AND_INTAKING:
                return SystemState.SCORING_AND_INTAKING;

            case OFF:
                return SystemState.OFF;

            default:
                return SystemState.IDLE;
        }
    }

    private void applyState() {
        switch (systemState) {
            case IDLE:
                intake.setWantedState(IntakeWantedState.IDLE);
                shooter.setWantedState(ShooterWantedState.IDLE);
                break;

            case INTAKING:
                shooter.setWantedState(ShooterWantedState.IDLE);
                intake.setWantedState(IntakeWantedState.COLLECTING);
                break;

            case SCORING:
                intake.setWantedState(IntakeWantedState.IDLE);
                shooter.setWantedState(ShooterWantedState.SHOOTING);
                break;

            case SCORING_AND_INTAKING:
                shooter.setWantedState(ShooterWantedState.SHOOTING);
                intake.setWantedState(IntakeWantedState.COLLECTING);
                break;

            case OFF:
                shooter.setWantedState(ShooterWantedState.IDLE);
                intake.setWantedState(IntakeWantedState.RAISED);

            default:
                break;
        }
    }

}
