package org.firstinspires.ftc.teamcode.mechanisms;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.data.Config;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.triggers.Trigger;

public class Intake implements Mechanism {
    // hardware components
    private final NextMotor intakeMotor1 = new NextMotor(
            Config.intakeMotor1Module,
            Config.intakeMotor1Port
    );
    private final NextMotor intakeMotor2 = new NextMotor(
            Config.intakeMotor2Module,
            Config.intakeMotor2Port
    );
    private final NextServo rampServo = new NextServo(
            Config.intakeRampServoModule,
            Config.intakeRampServoPort
    );

    public enum IntakeState {
        FORWARD, REVERSE, OFF, CALIBRATION // calib to be implemented later
    }

    // constants
    private final double FORWARD_POWER = 1.0;
    private final double REVERSE_POWER = -1.0;
    private final double OFF_POWER = 0.0;

    private final double RAMP_UP_POS = 0.0;
    private final double RAMP_DOWN_POS = 1.0;

    private final Trigger isStalled = new Trigger(this::isStalling);
    // variables used throughout code
    private IntakeState intakeState = IntakeState.OFF;
    private double currentPower;
    private double rampPosition;
    private boolean manualMode = false;

    public Intake(){
        intakeMotor1.setDirection(NextMotor.Direction.FORWARD);
        intakeMotor2.setDirection(NextMotor.Direction.FORWARD);
    }


    // setters

    public void setState(IntakeState state){
        intakeState = state;
    }

    public void forward(){
        setState(IntakeState.FORWARD);
    }

    public void reverse(){
        setState(IntakeState.REVERSE);
    }

    public void off(){
        setState(IntakeState.OFF);
    }

    public void rampUp(){
        rampPosition = RAMP_UP_POS;
    }

    public void rampDown(){
        rampPosition = RAMP_DOWN_POS;
    }

    public Command setRampUp() {
        return instant(this::rampUp);
    }

    public Command setRampDown() {
        return instant(this::rampDown);
    }

    public void setManualMode(boolean manualMode) {
        this.manualMode = manualMode;
    }


    // Command versions of the aforementioned functions
    public Command setForward(){
        return instant(this::forward);
    }

    public Command setReverse(){
        return instant(this::reverse);
    }

    public Command setOff(){
        return instant(this::off);
    }

    public Command toggleRamp(){
        if(rampPosition == RAMP_UP_POS){
            return instant(this::rampDown);
        }else{
            return instant(this::rampUp);
        }
    }

    public Command toggleManualMode(){
        return instant(() -> manualMode = !manualMode);
    }

    public boolean isStalling(){
        return intakeMotor1.isOverCurrent() || intakeMotor2.isOverCurrent();
    }

    // getters
    public IntakeState getIntakeState(){
        return this.intakeState;
    }

    public boolean isManualMode() {
        return manualMode;
    }


    @Override
    public void periodic(){
        switch(intakeState) {
            case FORWARD:
                if(!manualMode && isStalling()){
                    currentPower = OFF_POWER;
                }else{
                    currentPower = FORWARD_POWER;
                }

                break;
            case REVERSE:
                if(!manualMode && isStalling()){
                    currentPower = OFF_POWER;
                }else {
                    currentPower = REVERSE_POWER;
                }
                break;
            case OFF:
                currentPower = OFF_POWER;
                break;
        }

        intakeMotor1.setThrottle(currentPower);
        intakeMotor2.setThrottle(currentPower);
        rampServo.setPosition(rampPosition);
    }
}
