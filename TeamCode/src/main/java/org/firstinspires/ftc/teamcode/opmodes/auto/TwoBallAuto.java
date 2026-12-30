package org.firstinspires.ftc.teamcode.opmodes.auto;

import org.firstinspires.ftc.teamcode.ViperRobot;
import org.firstinspires.ftc.teamcode.opmodes.auto.setup.BaseAuto;
import org.firstinspires.ftc.teamcode.data.Alliance;

import dev.nextftc.robot.opmode.NextAutonomous;

@NextAutonomous(name = "Two Ball Auto", group = "Autonomous")
public class TwoBallAuto extends BaseAuto {
    public TwoBallAuto(ViperRobot robot) {
        super(robot, Alliance.BLUE);
        setAutoCommand(runnables.twoBallAutoRoutine());
    }
}
