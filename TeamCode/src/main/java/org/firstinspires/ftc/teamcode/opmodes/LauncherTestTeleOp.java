// COMPLETELY AI'd btw

package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.Launcher;

import dev.nextftc.robot.opmode.NextTeleop;

@TeleOp(name = "Launcher Test TeleOp", group = "Test")
@NextTeleop(name = "Launcher Test TeleOp")
public class LauncherTestTeleOp extends LinearOpMode {

    @Override
    public void runOpMode() throws InterruptedException {
        Launcher launcher = new Launcher();

        // Initial speed is set low (1000 RPM)
        launcher.setCalibTargetRPM(1000.0);

        telemetry.addData("Status", "Initialized Launcher Test TeleOp (Calib Mode)");
        telemetry.update();

        waitForStart();

        boolean lastDpadUp = false;
        boolean lastDpadDown = false;

        while (opModeIsActive()) {
            double triggerInput = gamepad1.right_trigger;

            if (triggerInput > 0.05) {
                // Trigger sets target RPM for steady ramping (max 5000 RPM)
                launcher.setCalibTargetRPM(triggerInput * 5000.0);
            } else if (gamepad1.a) {
                // Button A: Steadily ramp down to 0 RPM
                launcher.setCalibTargetRPM(0.0);
            } else if (gamepad1.x) {
                // Button X: Steadily ramp to medium 2500 RPM
                launcher.setCalibTargetRPM(2500.0);
            } else if (gamepad1.y) {
                // Button Y: Steadily ramp to high 4200 RPM
                launcher.setCalibTargetRPM(4200.0);
            }

            // D-Pad Up / Down to steadily adjust target RPM by +-250 RPM
            if (gamepad1.dpad_up && !lastDpadUp) {
                launcher.setCalibTargetRPM(Math.min(7000.0, launcher.getCalibTargetRPM() + 250.0));
            }
            if (gamepad1.dpad_down && !lastDpadDown) {
                launcher.setCalibTargetRPM(Math.max(0.0, launcher.getCalibTargetRPM() - 250.0));
            }
            lastDpadUp = gamepad1.dpad_up;
            lastDpadDown = gamepad1.dpad_down;

            // Periodic update for launcher PID/BangBang control and steady ramping
            launcher.periodic();

            // Telemetry output
            telemetry.addData("Launcher State", launcher.getLauncherState());
            telemetry.addData("Calib Target RPM", launcher.getCalibTargetRPM());
            telemetry.addData("Current Target RPM", launcher.getTargetVelocity());
            telemetry.addData("Current Actual RPM", launcher.getCurrentRPM());
            telemetry.addData("Error", launcher.getError());
            telemetry.addData("BangBang Active", launcher.isBangActive());
            telemetry.update();
        }
    }
}
