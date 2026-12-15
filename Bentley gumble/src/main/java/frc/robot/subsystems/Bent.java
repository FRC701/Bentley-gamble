// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

import com.ctre.phoenix6.hardware.TalonFX;
public class Bent extends SubsystemBase {
  
  private TalonFX m_IntakeMotor;

  public IntakeState m_IntakeState;

  public enum IntakeState {
    S_Spin,
    S_Stop,
    S_Move
  }

  /** Creates a new Bent. */
  public Bent() {
    m_IntakeMotor = new TalonFX(Constants.IntakeConstants.IntakeMotor);
    m_IntakeState = IntakeState.S_Spin;
  }
  public void runintakestate(){
    switch (m_IntakeState) {
      case S_Spin:
      SpinIntakeMotor();
      break;
      case S_Stop:
      StopIntakeMotor();
      break;
      case S_Move:
      MoveIntakeMotor(12);
      break;
    }
  }
public void SpinIntakeMotor(){
  m_IntakeMotor.setVoltage(10);
}
  public void StopIntakeMotor(){
    m_IntakeMotor.setVoltage(0);
  }
  public void MoveIntakeMotor(double speed){
    m_IntakeMotor.setVoltage(speed * 12);
  }

  @Override
  public void periodic() {
    SmartDashboard.putString("IntakeState", m_IntakeState.toString());
    runintakestate();
    // This method will be called once per scheduler run
  }
}
