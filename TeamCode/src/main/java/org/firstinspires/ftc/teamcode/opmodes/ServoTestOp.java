package org.firstinspires.ftc.teamcode.opmodes;

import static com.pedropathing.ivy.commands.Commands.instant;

import org.firstinspires.ftc.teamcode.ViperRobot;
import org.firstinspires.ftc.teamcode.data.Config;

import dev.nextftc.hardware.actuators.NextServo;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextUtility;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextUtility(name = "Turret Servos Test")
public class ServoTestOp extends NextOpMode {

    private final NextServo leftTurretServo = new NextServo(
            Config.leftTurretServoModule, Config.leftTurretServoPort, 0.001
    );

    private final NextServo rightTurretServo = new NextServo(
            Config.rightTurretServoModule, Config.rightTurretServoPort, 0.001
    );

    private final double CHANGE_DELTA = 0.01;

    public ServoTestOp(ViperRobot robot) {
        super(robot);
    }

    @Override
    public void start() {
        CommandGamepad gp1 = new CommandGamepad(gamepad1);

        gp1.dpadUp().onTrue(instant(() -> {
            leftTurretServo.setPosition(leftTurretServo.getPosition() + CHANGE_DELTA);
        }));

        gp1.dpadDown().onTrue(instant(() -> {
            leftTurretServo.setPosition(leftTurretServo.getPosition() - CHANGE_DELTA);
        }));

        gp1.dpadRight().onTrue(instant(() -> {
            rightTurretServo.setPosition(rightTurretServo.getPosition() + CHANGE_DELTA);
        }));

        gp1.dpadLeft().onTrue(instant(() -> {
            rightTurretServo.setPosition(rightTurretServo.getPosition() - CHANGE_DELTA);
        }));
    }

    @Override
    public void periodic() {
        telemetry.addLine("Instructions: dpad up and down to change left turret servo position.");
        telemetry.addLine("dpad right and left to change right turret servo pos");
        telemetry.addData("Left Turret Servo Position", leftTurretServo.getPosition());
        telemetry.addData("Right Turret Servo Position", rightTurretServo.getPosition());
    }
}
