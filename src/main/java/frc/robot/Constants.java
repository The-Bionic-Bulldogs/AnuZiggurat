// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;


/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;

  }
  public static class ShooterConstants {
    public static final int kMotorIdOne = 4; //id of LeftLeader motor
    public static final int kMotorIdTwo = 5; //id of RightLeader motor
    public static final int kMotorIdThree = 6; //id of LeftFollower motor
    public static final int kMotorIdFour = 7; //id of RightFollower motor
    public static final int kMotorIdFive = 8; //id of RightFollowerTwo motor

    public static final double kFwdSpeed = 1.0; //motor power for intake/outtake
    public static final double kRevSpeed = -0.5; //should be negative
  }
  public static class DriveConstants { 
    public static final boolean kInverted = false; //invert motor
    public static final double kFwdSpeed = 1; //motor power for intake/outtake
    public static final double kRevSpeed = -0.5; //should be negative
    public static final int kMotorIdOne = 0; //id of left leader motor
    public static final int kMotorIdTwo = 1; //id of left follower motor
    public static final int kMotorIdThree = 2; //id of right leader motor
    public static final int kMotorIdFour = 3; //id of right follower motor
  }

}
