package org.firstinspires.ftc.teamcode.opmodes.utilops;

import static com.pedropathing.ivy.commands.Commands.instant;

import org.firstinspires.ftc.teamcode.ViperRobot;

import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextUtility;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextUtility(name = "Launcher Full Power")
public class LauncherFullPowerOp extends NextOpMode {

    private final ViperRobot robot;

    public LauncherFullPowerOp(ViperRobot robot) {
        super(robot);
        this.robot = robot;
        robot.getTurret().setAutoAim(false);
    }

    @Override
    public void start() {
        // Immediately run launcher at full 100% power
        robot.getLauncher().setFullPower();

        CommandGamepad gp1 = new CommandGamepad(gamepad1);

        // Controls
        gp1.y().onTrue(instant(() -> robot.getLauncher().setFullPower()));
        gp1.a().onTrue(instant(() -> robot.getLauncher().stopPower()));
        gp1.b().onTrue(instant(() -> robot.getLauncher().stopPower()));
    }

    @Override
    public void periodic() {
        telemetry.addData("Status", "Running at Full Power (1.0 Throttle)");
        telemetry.addData("Launcher Power", robot.getLauncher().getPower());
        telemetry.addData("Current RPM", robot.getLauncher().getCurrentRPM());
        telemetry.addData("Power Mode", robot.getLauncher().isPowerMode());
    }
}
