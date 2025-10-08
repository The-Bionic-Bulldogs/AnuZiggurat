// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ShooterConstants;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
//import Constants.ShooterConstants;
public class Shooter extends SubsystemBase {
  
  private final WPI_TalonSRX LeftLeader = new WPI_TalonSRX(ShooterConstants.kMotorIdOne); //ID 4
  private final WPI_TalonSRX LeftFollower = new WPI_TalonSRX(ShooterConstants.kMotorIdThree); //ID 6

  private final WPI_TalonSRX RightLeader = new WPI_TalonSRX(ShooterConstants.kMotorIdTwo); //ID 5
  private final WPI_TalonSRX RightFollower = new WPI_TalonSRX(ShooterConstants.kMotorIdFour); //ID 7
  private final WPI_TalonSRX RightFollowerTwo = new WPI_TalonSRX(ShooterConstants.kMotorIdFive); //ID 8

  public Shooter(){
   LeftLeader.setNeutralMode(NeutralMode.Coast);
   LeftFollower.setNeutralMode(NeutralMode.Coast);
   
   RightLeader.setNeutralMode(NeutralMode.Coast);
   RightFollower.setNeutralMode(NeutralMode.Coast);
   RightFollowerTwo.setNeutralMode(NeutralMode.Coast);

    LeftFollower.follow(LeftLeader);
    
    RightFollower.follow(RightLeader);
    RightFollowerTwo.follow(RightLeader);

    LeftLeader.setInverted(false);
    RightLeader.setInverted(true);

  }

  public Command runShooter(double speed){
    return this.run(() -> {
      LeftLeader.set(ControlMode.PercentOutput, speed);
      RightLeader.set(ControlMode.PercentOutput, speed);
    }).withName("Run Shooter");
  }

  public Command stopShooter(){
    return this.run(() -> 
    {
      LeftLeader.set(ControlMode.PercentOutput, 0);
      RightLeader.set(ControlMode.PercentOutput, 0);
    }).withName("Stop Shooter");
  }

  public void periodic() {
    // This method will be called once per scheduler run
  }

}
