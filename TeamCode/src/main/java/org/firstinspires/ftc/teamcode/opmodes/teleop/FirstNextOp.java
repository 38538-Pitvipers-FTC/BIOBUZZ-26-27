package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;

import org.firstinspires.ftc.teamcode.ViperRobot;

import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;

@NextTeleop(name = "Advik S is Fat")
public class FirstNextOp extends NextOpMode {
    private final ViperRobot robot;

    public FirstNextOp(ViperRobot robot) {
        super(robot);
        this.robot = robot;
    }

    @Override
    public void start() {
        robot.getChassis().initPinpoint(new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD
        ));

        robot.getChassis().startDrive(gamepad1); // starts a robot centric drive
    }
}