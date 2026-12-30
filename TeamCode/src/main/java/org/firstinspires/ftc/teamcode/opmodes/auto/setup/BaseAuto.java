package org.firstinspires.ftc.teamcode.opmodes.auto.setup;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.ViperRobot;
import org.firstinspires.ftc.teamcode.data.Alliance;

import dev.nextftc.robot.opmode.NextAutonomous;
import dev.nextftc.robot.opmode.NextOpMode;

@NextAutonomous(name = "Base Auto")
@Disabled
public class BaseAuto extends NextOpMode {
    protected final ViperRobot robot;
    protected Runnables runnables;
    protected Pose startingPose;
    protected Command autoCommand;

    protected BaseAuto(ViperRobot robot, Alliance alliance) {
        super(robot);
        this.robot = robot;

        Alliance.currentAlliance = alliance;

        this.runnables = new Runnables(robot);
        this.startingPose = runnables.paths.startingPose;

        robot.getFollower();
    }

    public void setAutoCommand(Command command) {
        this.autoCommand = command;
    }

    public void setStartingPose(Pose pose) {
        this.startingPose = pose;
    }

    @Override
    public void start() {
        robot.getFollower().setPose(startingPose);
        if (autoCommand != null) {
            autoCommand.schedule();
        }
    }

    @Override
    public void periodic() {
        robot.getFollower().update();
        telemetry.addData("POSE", robot.getFollower().pose());
    }
}