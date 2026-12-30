package org.firstinspires.ftc.teamcode.mechanisms;

import static dev.nextftc.units.Units.Degrees;
import static dev.nextftc.units.Units.RotationsPerMinute;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.math.Velocity;

import org.firstinspires.ftc.teamcode.data.BangBang;
import org.firstinspires.ftc.teamcode.data.Calc;
import org.firstinspires.ftc.teamcode.data.Config;

import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.Mechanism;
import dev.nextftc.telemetry.Telemetry;

public class Launcher implements Mechanism {

    public enum LauncherState {
        IDLE, SPINUP, READY, CALIB
    }

    private final NextMotor rightLauncher = new NextMotor(
            Config.rightLauncherMotorModule, Config.rightLauncherMotorPort, Degrees.of(360.0 / 28.0)
    );
    private final NextMotor leftLauncher = new NextMotor(
            Config.leftLauncherMotorModule, Config.leftLauncherMotorPort, Degrees.of(360.0 / 28.0)
    );

    private final double READY_TOLERANCE = 25.0;
    private final double EXIT_TOLERANCE = 75.0;

    private double IDLE_SPEED = 1500.0; // Standby pre-spin speed (RPM)
    private final double CLOSE_SPEED = 5000.0;
    private final double FAR_SPEED = 7000.0;


    private final double BANG_THRESHOLD = 1000;
    private final double BANG_POWER = 1.0;
    private final double BANG_HYSTERESIS = 10.0;

    private boolean bangBangEnabled = true;
    private final BangBang bangBang = new BangBang(BANG_POWER, BANG_HYSTERESIS);

    public static final double KP_STEP = 0.0001;
    public static final double KS_STEP = 0.001;
    public static final double KV_STEP = 0.00001;

    private double kV = 0.00016;
    private double kS = 0.0565;
    private double kP = 0.0001;

    private double targetVelocity = 0.0;
    private double calibTargetRPM = 1000.0;
    private double calibRampRate = 400.0; // RPM per second steady ramp rate
    private long lastTimeNanos = System.nanoTime();

    private double offset = 0.0;
    private double error = 0.0;

    private boolean powerMode = false;
    private boolean bangActive = false;

    public LauncherState launcherState = LauncherState.IDLE;

    public Launcher() {
        setIdle();

        leftLauncher.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.FLOAT);
        rightLauncher.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.FLOAT);

        leftLauncher.follow(rightLauncher, NextMotor.Direction.FORWARD);
        rightLauncher.setDirection(NextMotor.Direction.REVERSE);

        rightLauncher.getVelocityConstants().setKV(kV);
        rightLauncher.getVelocityConstants().setKS(kS);
        rightLauncher.getVelocityConstants().setKP(kP);
    }

    public double getPower() {
        return rightLauncher.getThrottle();
    }

    public double getTargetVelocity() {
        return targetVelocity;
    }

    public double getCurrentRPM() {
        return rightLauncher.getEncoderVelocity().into(RotationsPerMinute);
    }

    public boolean isPowerMode() {
        return powerMode;
    }

    public boolean isIdle() {
        return launcherState == LauncherState.IDLE;
    }

    public boolean isSpinUp() {
        return launcherState == LauncherState.SPINUP;
    }

    public boolean isReady() {
        return launcherState == LauncherState.READY;
    }

    public boolean isCalib() {
        return launcherState == LauncherState.CALIB;
    }

    public boolean isAtVelocity() {
        return error <= READY_TOLERANCE;
    }

    public void setPowerMode(boolean powerMode) {
        this.powerMode = powerMode;
    }

    public void setFullPower() {
        setPowerMode(true);
        rightLauncher.setThrottle(1.0);
    }

    public void stopPower() {
        setPowerMode(true);
        rightLauncher.setThrottle(0.0);
    }

    public void setIdle() {
        this.launcherState = LauncherState.IDLE;
        this.targetVelocity = IDLE_SPEED;
    }

    public void setSpinUp() {
        this.launcherState = LauncherState.SPINUP;
    }

    public void setReady() {
        this.launcherState = LauncherState.READY;
    }

    public void setCalib() {
        this.launcherState = LauncherState.CALIB;
    }

    public void setCalibTargetRPM(double target) {
        this.calibTargetRPM = target;
        setCalib();
    }

    public double getCalibTargetRPM() {
        return calibTargetRPM;
    }

    public void setCalibRampRate(double rateRPMPerSec) {
        this.calibRampRate = rateRPMPerSec;
    }

    public double getCalibRampRate() {
        return calibRampRate;
    }

    public void setBangBangEnabled(boolean enabled) {
        this.bangBangEnabled = enabled;
    }

    public boolean isBangBangEnabled() {
        return bangBangEnabled;
    }

    public boolean getBangBangEnabled() {
        return bangBangEnabled;
    }

    public boolean isBangActive() {
        return bangActive;
    }

    public LauncherState getLauncherState() {
        return launcherState;
    }

    public void setKV(double kV) {
        this.kV = kV;
        rightLauncher.getVelocityConstants().setKV(kV);
    }

    public void setKS(double kS) {
        this.kS = kS;
        rightLauncher.getVelocityConstants().setKS(kS);
    }

    public void setKP(double kP) {
        this.kP = kP;
        rightLauncher.getVelocityConstants().setKP(kP);
    }

    public double getKV() {
        return kV;
    }

    public double getKS() {
        return kS;
    }

    public double getKP() {
        return kP;
    }

    public double getOffset() {
        return offset;
    }

    public double getError() {
        return error;
    }

    public void setError(double error) {
        this.error = error;
    }

    public void setTargetVelocity(double RPM) {
        setPowerMode(false);
        targetVelocity = RPM;
        rightLauncher.setVelocitySetpoint(RotationsPerMinute.of(RPM + offset));

        if (RPM == IDLE_SPEED || RPM <= 0.0) {
            this.launcherState = LauncherState.IDLE;
            return;
        }

        if (!isCalib()) {
            setSpinUp();
        }
    }

    public void setOffset(double offset) {
        this.offset = offset;
    }

    public void autoSetVelocity(Pose current, Pose goal) {
        setTargetVelocity(Calc.launcherVelocity(current, goal));
    }

    public void launchOnTheMove(Pose robotPose, Velocity robotVelocity, Pose goalPose) {
        double requiredVelocity = Calc.launchOnTheMove(robotPose, robotVelocity, goalPose);
        setTargetVelocity(requiredVelocity);
    }

    public void launchOnTheMove(Pose robotPose, Velocity robotVelocity) {
        Pose goalPose = Calc.calcCurrentGoal(robotPose);
        launchOnTheMove(robotPose, robotVelocity, goalPose);
    }


    public void increaseKS() {
        setKS(kS + KS_STEP);
    }

    public void decreaseKS() {
        setKS(Math.max(0.0, kS - KS_STEP));
    }

    public void increaseKP() {
        setKP(kP + KP_STEP);
    }

    public void decreaseKP() {
        setKP(Math.max(0.0, kP - KP_STEP));
    }

    private void increaseOffset() {
        this.offset = offset + 25;
    }

    private void decreaseOffset() {
        this.offset = offset - 25;
    }

    public void adjustOffset(boolean increase) {
        if (increase) {
            increaseOffset();
        } else {
            decreaseOffset();
        }
    }

    public void incrementRPM() {
        setTargetVelocity(targetVelocity + 25);
    }

    public void decrementRPM() {
        setTargetVelocity(targetVelocity - 25);
    }

    public void incrementRPM(double val) {
        setTargetVelocity(getTargetVelocity() + val);
    }

    public void decrementRPM(double val) {
        setTargetVelocity(getTargetVelocity() - val);
    }

    public void updateState() {
        if (isIdle()) return;

        error = Math.abs(getCurrentRPM() - (targetVelocity + offset));

        if (isReady()) {
            if (error > EXIT_TOLERANCE) setSpinUp();
        } else {
            if (error <= READY_TOLERANCE) setReady();
        }
    }

    private void applyControl() {
        double goal = targetVelocity + offset;
        double rpm = getCurrentRPM();

        if (bangBangEnabled && (goal - rpm) > BANG_THRESHOLD) {
            rightLauncher.setThrottle(bangBang.calculate(goal, rpm));
            bangActive = true;
        } else if (bangActive) {
            rightLauncher.setVelocitySetpoint(RotationsPerMinute.of(goal));
            bangActive = false;
        }
    }

    public void PID() {
        Telemetry.log("kV", kV);
        Telemetry.log("kS", kS);
        Telemetry.log("kP", kP);
    }

    @Override
    public void periodic() {
        long now = System.nanoTime();
        double dt = (now - lastTimeNanos) / 1e9;
        if (dt > 0.5) dt = 0.02;
        lastTimeNanos = now;

        if (isCalib()) {
            double diff = calibTargetRPM - targetVelocity;
            if (Math.abs(diff) > 0.1) {
                double step = Math.copySign(Math.min(Math.abs(diff), calibRampRate * dt), diff);
                targetVelocity = targetVelocity + step;
            }
        }

        updateState();

        if (isIdle() && !powerMode) {
            setTargetVelocity(IDLE_SPEED);
        }

        if (!powerMode) {
            applyControl();
        }

        rightLauncher.update();
    }
}
