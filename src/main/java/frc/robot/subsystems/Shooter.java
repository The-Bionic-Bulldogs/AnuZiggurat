// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ShooterConstants;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.InvertType;
import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
public class Shooter extends SubsystemBase {
  
  private final WPI_TalonSRX LeftFeeder = new WPI_TalonSRX(ShooterConstants.kMotorIdOne); //ID 4
  private final WPI_TalonSRX RightFeeder = new WPI_TalonSRX(ShooterConstants.kMotorIdTwo); //ID 5

  private final WPI_TalonSRX LeftShooter = new WPI_TalonSRX(ShooterConstants.kMotorIdThree); //ID 6
  private final WPI_TalonSRX RightLeader = new WPI_TalonSRX(ShooterConstants.kMotorIdFour); //ID 7
  private final TalonFX      RightFollower = new TalonFX(ShooterConstants.kMotorIdFive); //ID 8

  public Shooter(){
   LeftFeeder.setNeutralMode(NeutralMode.Coast);
    RightFeeder.setNeutralMode(NeutralMode.Coast);
   LeftFeeder.setInverted(false);
    RightFeeder.setInverted(true);

   RightLeader.setNeutralMode(NeutralMode.Coast);
   RightFollower.setNeutralMode(NeutralModeValue.Coast);
  

    LeftShooter.setNeutralMode(NeutralMode.Coast);
    RightLeader.setInverted(true);
    
   

  }

  public Command runFeeder(double speed){
    return this.run(() -> {
      LeftFeeder.set(ControlMode.PercentOutput, speed);
      RightFeeder.set(ControlMode.PercentOutput, speed);
    }).withName("Run Feeder");
  }

  public Command stopFeeder(){
    return this.run(() -> 
    {
      LeftFeeder.set(ControlMode.PercentOutput, 0);
      RightFeeder.set(ControlMode.PercentOutput, 0);
    }).withName("Stop Feeder");
  }

  public Command runShooter(double speed){
    return this.run(() -> {
      LeftShooter.set(ControlMode.PercentOutput, speed);
      RightLeader.set(ControlMode.PercentOutput, speed);
      RightFollower.set(-speed);
    }).withName("Run Shooter");
  }

  public Command stopShooter(){
    return this.run(() -> 
    {
      LeftShooter.set(ControlMode.PercentOutput, 0);
      RightLeader.set(ControlMode.PercentOutput, 0);
      RightFollower.set(0);
    }).withName("Stop Shooter");
  }

  public void periodic() {
    // This method will be called once per scheduler run
  }

}
