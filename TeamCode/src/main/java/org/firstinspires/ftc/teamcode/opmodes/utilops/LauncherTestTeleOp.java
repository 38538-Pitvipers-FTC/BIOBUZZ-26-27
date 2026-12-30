package org.firstinspires.ftc.teamcode.opmodes.utilops;

import static com.pedropathing.ivy.commands.Commands.instant;

import org.firstinspires.ftc.teamcode.ViperRobot;

import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.opmode.NextUtility;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextUtility(name = "Launcher PID Test")
public class LauncherTestTeleOp extends NextOpMode {

    private final ViperRobot robot;

    public LauncherTestTeleOp(ViperRobot robot) {
        super(robot);
        this.robot = robot;
        robot.getLauncher().setBangBangEnabled(false);
        robot.getTurret().setAutoAim(false);
    }

    @Override
    public void start() {
        robot.getLauncher().setTargetVelocity(0.0);

        CommandGamepad gp1 = new CommandGamepad(gamepad1);

        // Adjust kS with D-Pad Up / Down
        gp1.dpadUp().onTrue(instant(() -> robot.getLauncher().increaseKS()));
        gp1.dpadDown().onTrue(instant(() -> robot.getLauncher().decreaseKS()));

        // Adjust kP with D-Pad Right / Left
        gp1.dpadRight().onTrue(instant(() -> robot.getLauncher().increaseKP()));
        gp1.dpadLeft().onTrue(instant(() -> robot.getLauncher().decreaseKP()));

        // Target Velocity controls
        gp1.y().onTrue(instant(() -> robot.getLauncher().incrementRPM(100.0)));
        gp1.a().onTrue(instant(() -> robot.getLauncher().decrementRPM(100.0)));
        gp1.b().onTrue(instant(() -> robot.getLauncher().setTargetVelocity(0.0)));

        // Toggle Bang-Bang mode
        gp1.x().onTrue(instant(() -> robot.getLauncher().setBangBangEnabled(!robot.getLauncher().getBangBangEnabled())));
    }

    @Override
    public void periodic() {
        telemetry.addData("Target RPM", robot.getLauncher().getTargetVelocity());
        telemetry.addData("Current RPM", robot.getLauncher().getCurrentRPM());
        telemetry.addData("Error RPM", robot.getLauncher().getTargetVelocity() - robot.getLauncher().getCurrentRPM());
        telemetry.addData("kP", robot.getLauncher().getKP());
        telemetry.addData("kS", robot.getLauncher().getKS());
        telemetry.addData("kV", robot.getLauncher().getKV());
        telemetry.addData("BangBang Enabled", robot.getLauncher().getBangBangEnabled());
        telemetry.addData("BangBang Active", robot.getLauncher().isBangActive());
        telemetry.addData("Launcher State", robot.getLauncher().getLauncherState());
    }
}
