package org.frc6423.robot.subsystems.superstructure.Spindexer;

import com.ctre.phoenix6.CANBus;

import org.wpilib.command3.Command;

import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.hardware.TalonFX;
import org.wpilib.command3.Mechanism;

public class Spindexer implements Mechanism {
    private final TalonFX spindexerMotor = new TalonFX(1, new CANBus("rio")); // Check ArmIO for exact constructor args
    private final DutyCycleOut spinRequest = new DutyCycleOut(0);

    public Spindexer() {
        
    }

    public void setSpeed(double speed) {
        spindexerMotor.setControl(spinRequest.withOutput(speed));
    }

    public Command spinCommand(double speed) {
        return run(
            coroutine -> {
            try {
                while (true) {
                setSpeed(speed);
                coroutine.yield();
                }
            } finally {
                stop();
            }
            })
        .named("Spin Spindexer");
    }



    public void stop() {
        spindexerMotor.setControl(spinRequest.withOutput(0));
    }

    public void periodic() {

    }
}
