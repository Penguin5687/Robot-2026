package frc.robot.commands.turret;

import static edu.wpi.first.units.Units.Degree;
import static edu.wpi.first.units.Units.RotationsPerSecond;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.units.measure.AngularVelocity;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.RobotContainer;
import frc.robot.libraries.ProjectileSimulation.TargetErrorCode;
import frc.robot.libraries.ProjectileSimulation.TargetSolution;
import frc.robot.subsystems.turret.TurretSubsystem.TurretState;

public class ToggleFixedAimCommand extends Command{
    
    public ToggleFixedAimCommand() {
        addRequirements(RobotContainer.turretSubsystem);
    }
    
    @Override
    public void initialize() {

    }

    @Override
    public void execute() {
        RobotContainer.turretSubsystem.requestDesiredState(TurretState.READY, 5);

        TargetSolution targetSolution = RobotContainer.calculationSubsystem.getTargetSolutions();
        if (targetSolution.errorCode() == TargetErrorCode.NONE) {


            RobotContainer.turretSubsystem.setTurretYaw(Degree.of(0), false);

            //RobotContainer.turretSubsystem.setTurretPitch(Degree.of(90).minus(targetSolution.launchPitch()));
            RobotContainer.turretSubsystem.setTurretPitch(Degree.of(20));

            
            //AngularVelocity shooterSpeed = RobotContainer.calculationSubsystem.getProjectileSimulation().convertVelocityToShooterSpeed(targetSolution.launchSpeed(), Constants.ShooterConstants.SHOOTER_WHEEL_RADIUS, Constants.FuelPhysicsConstants.EFFICENCY);
            
            //AngularVelocity shooterSpeed = Constants.ShooterConstants.SHOOTER_MAX_VELOCITY;
            

            //RobotContainer.shooterSubsystem.setTargetSpeed(RotationsPerSecond.of(9));
            final AngularVelocity shootervelocity = RotationsPerSecond.of(38);
            RobotContainer.shooterSubsystem.setTargetSpeed(shootervelocity);
        }

        
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        RobotContainer.turretSubsystem.requestDesiredState(TurretState.IDLE, 5);
    }
}
