package org.firstinspires.ftc.teamcode.opmodes.auto;

import org.firstinspires.ftc.teamcode.ViperRobot;
import org.firstinspires.ftc.teamcode.opmodes.auto.setup.BaseAuto;
import org.firstinspires.ftc.teamcode.data.Alliance;

import dev.nextftc.robot.opmode.NextAutonomous;

@NextAutonomous(name = "Leave Auto Close", group = "Autonomous")
public class LeaveAutoClose extends BaseAuto {
    public LeaveAutoClose(ViperRobot robot) {
        super(robot, Alliance.BLUE);
        setStartingPose(runnables.paths.leaveAutoStart);
        setAutoCommand(runnables.leaveAutoCloseRoutine());
    }
}
