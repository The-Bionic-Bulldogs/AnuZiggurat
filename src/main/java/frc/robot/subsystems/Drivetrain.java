package frc.robot.subsystems;

import frc.robot.Constants.DriveConstants;
import com.ctre.phoenix.motorcontrol.InvertType;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.WPI_VictorSPX;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
public class Drivetrain extends SubsystemBase {
    // Left side motors
    private final WPI_VictorSPX leftLeader = new WPI_VictorSPX(DriveConstants.kMotorIdOne); //id of left leader motor ( 0 )
    private final WPI_VictorSPX leftFollower1 = new WPI_VictorSPX(DriveConstants.kMotorIdTwo); //id of left follower motor ( 1 )
    
    // Right side motors
    private final WPI_VictorSPX rightLeader = new WPI_VictorSPX(DriveConstants.kMotorIdThree); //id of right leader motor ( 2 )
    private final WPI_VictorSPX rightFollower1 = new WPI_VictorSPX(DriveConstants.kMotorIdFour); //id of right follower motor ( 3 )
    

    private final DifferentialDrive Drive;

    public Drivetrain() {
        // Set followers to follow the leaders
        leftFollower1.follow(leftLeader);
        rightFollower1.follow(rightLeader);
        
        // Set neutral modes of left motors ( Brake )
        leftLeader.setNeutralMode(NeutralMode.Brake);
        leftFollower1.setNeutralMode(NeutralMode.Brake);
        // Set neutral modes of right motors ( Brake )
        rightLeader.setNeutralMode(NeutralMode.Brake);
        rightFollower1.setNeutralMode(NeutralMode.Brake);
        // Invert the left side motors
        leftLeader.setInverted(true);
        rightLeader.setInverted(false);
        // Invert the followers
        leftFollower1.setInverted(InvertType.FollowMaster);
        rightFollower1.setInverted(InvertType.FollowMaster);



        
        
        // Initialize the DifferentialDrive with the left and right leaders
        Drive = new DifferentialDrive(leftLeader, rightLeader);
    }
    public void arcadeDrive(double forward, double rotation) {
        Drive.arcadeDrive(forward, rotation);
    }

    public void tankDrive(double leftSpeed, double rightSpeed) {
        Drive.tankDrive(leftSpeed, rightSpeed);
    }


    public void stop() {
        Drive.stopMotor();
    }

    @Override
    public void periodic() {
        // This method will be called once per scheduler run
    }



}
