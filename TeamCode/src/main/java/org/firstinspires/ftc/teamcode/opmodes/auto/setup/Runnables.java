package org.firstinspires.ftc.teamcode.opmodes.auto.setup;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.ViperRobot;

public class Runnables {
    private final ViperRobot robot;
    public final PathsAndPoses paths;

    public Runnables(ViperRobot robot) {
        this.robot = robot;
        this.paths = new PathsAndPoses();
    }

    public Command twoBallAutoRoutine() {
        return sequential(
                // Path 1
                robot.moveToPoint(paths.path1()),
                // Start intaking
                instant(() -> robot.intake.rampDown()),
                robot.intake.setForward(),

                // Path 2
                robot.moveToPoint(paths.path2()),
                // Stop intake, spin up launcher
                robot.intake.setOff(),
                instant(() -> robot.intake.rampUp()),
                instant(() -> robot.launcher.setTargetVelocity(5000)),

                // Path 3
                robot.moveToPoint(paths.path3()),

                // Path 4
                robot.moveToPoint(paths.path4()),
                instant(() -> robot.launcher.setIdle())
        );
    }

    public Command leaveAutoCloseRoutine() {
        return sequential(
                robot.moveToPoint(paths.leaveAutoPath1())
        );
    }
}
