package org.firstinspires.ftc.teamcode.opmodes.utilops;

import org.firstinspires.ftc.teamcode.ViperRobot;

import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.opmode.NextUtility;
import dev.nextftc.robot.triggers.CommandGamepad;

@NextUtility(name = "Intake Test")
public class IntakeTestOp extends NextOpMode {

    private final ViperRobot robot;

    public IntakeTestOp(ViperRobot robot) {
        super(robot);
        this.robot = robot;
        robot.getTurret().setAutoAim(false);
    }

    @Override
    public void start() {
        CommandGamepad gp1 = new CommandGamepad(gamepad1);

        // A: Run intake forward
        gp1.a().onTrue(robot.intake.setForward());

        // X: Run intake reverse
        gp1.x().onTrue(robot.intake.setReverse());

        // B: Turn intake off
        gp1.b().onTrue(robot.intake.setOff());

        // Y: Toggle ramp
        gp1.y().onTrue(robot.intake.toggleRamp());
    }

    @Override
    public void periodic() {
        telemetry.addLine("Intake Test Instructions:");
        telemetry.addLine("A: Intake Forward | X: Intake Reverse | B: Intake Off | Y: Toggle Ramp");
        telemetry.addData("Intake State", robot.intake.getIntakeState());
    }
}
