package org.firstinspires.ftc.teamcode.opmodes.utilops;

import static com.pedropathing.ivy.commands.Commands.instant;

import org.firstinspires.ftc.teamcode.ViperRobot;
import org.firstinspires.ftc.teamcode.data.Calc;
import org.firstinspires.ftc.teamcode.data.Config;

import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextUtility;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextUtility(name = "Turret Servos Test")
public class TurretTestTeleOp extends NextOpMode {

    private final NextServo leftTurretServo = new NextServo(
            Config.leftTurretServoModule, Config.leftTurretServoPort, 0.001
    );

    private final NextServo rightTurretServo = new NextServo(
            Config.rightTurretServoModule, Config.rightTurretServoPort, 0.001
    );

    private final double CHANGE_DELTA = 0.01;

    public TurretTestTeleOp(ViperRobot robot) {
        super(robot);
        robot.getTurret().setAutoAim(false);
    }

    @Override
    public void start() {
        CommandGamepad gp1 = new CommandGamepad(gamepad1);

        // D-Pad Up: Increase BOTH turret servos together
        gp1.dpadUp().onTrue(instant(() -> {
            double nextPos = Calc.clamp(leftTurretServo.getPosition() + CHANGE_DELTA, 0.0, 1.0);
            leftTurretServo.setPosition(nextPos);
            rightTurretServo.setPosition(nextPos);
        }));

        // D-Pad Down: Decrease BOTH turret servos together
        gp1.dpadDown().onTrue(instant(() -> {
            double nextPos = Calc.clamp(leftTurretServo.getPosition() - CHANGE_DELTA, 0.0, 1.0);
            leftTurretServo.setPosition(nextPos);
            rightTurretServo.setPosition(nextPos);
        }));

        // Presets: Y = 1.0 (Max), A = 0.0 (Min), B = 0.5 (Center)
        gp1.y().onTrue(instant(() -> {
            leftTurretServo.setPosition(1.0);
            rightTurretServo.setPosition(1.0);
        }));

        gp1.a().onTrue(instant(() -> {
            leftTurretServo.setPosition(0.0);
            rightTurretServo.setPosition(0.0);
        }));

        gp1.b().onTrue(instant(() -> {
            leftTurretServo.setPosition(0.5);
            rightTurretServo.setPosition(0.5);
        }));
    }

    @Override
    public void periodic() {
        telemetry.addLine("Instructions:");
        telemetry.addLine("DPad Up / Down: Increase / Decrease BOTH turret servos together");
        telemetry.addLine("Button Y: Both to 1.0 | A: Both to 0.0 | B: Both to 0.5");
        telemetry.addData("Left Turret Servo Position", leftTurretServo.getPosition());
        telemetry.addData("Right Turret Servo Position", rightTurretServo.getPosition());
    }
}
