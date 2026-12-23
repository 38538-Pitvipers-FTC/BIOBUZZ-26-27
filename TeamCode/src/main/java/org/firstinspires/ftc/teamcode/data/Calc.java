package org.firstinspires.ftc.teamcode.data;

import com.pedropathing.math.Pose;
import com.pedropathing.math.Velocity;

public class Calc {
    // Biobuzz Field Goal/Hive Poses
    public static final Pose RED_AUDIENCE_HIVE = new Pose(58.0, 53.0, 0.0);
    public static final Pose RED_FAR_HIVE = new Pose(58.0, 88.0, 0.0);
    public static final Pose BLUE_AUDIENCE_HIVE = new Pose(84.0, 53.0, 0.0);
    public static final Pose BLUE_FAR_HIVE = new Pose(84.0, 88.0, 0.0);

    // Turret angle calculation
    public static double turretMath(Pose goal, Pose robot) {
        double fieldAngle = Math.atan2(goal.y() - robot.y(), goal.x() - robot.x());
        return fieldAngle - robot.heading();
    }

    // Launcher Math
    public static double launcherVelocity(Pose p, Pose g){
        return launcherVelocity(Math.hypot(
                Math.abs(p.x() - g.x()),
                Math.abs(p.y() - g.y())
        ));
    }

    private static double launcherVelocity(double distance) {
        return 0.0;
        // TODO : use a regression model for this when we get launcher for now its just this
    }

    public static double launchOnTheMove(Pose r, Velocity v, Pose g){
        double flightTime = ballFlightTime(r, g);
        double imaginaryX = r.x() + v.vx * flightTime;
        double imaginaryY = r.y() + v.vy * flightTime;

        return launcherVelocity(new Pose(imaginaryX, imaginaryY), g);
    }

    public static double ballFlightTime(Pose p, Pose g){
        // TODO: use regression
        return ballFlightTime(Math.hypot(
                Math.abs(p.x() - g.x()),
                Math.abs(p.y() - g.y())
        ));
    }

    private static double ballFlightTime(double distance) {
        return 0.0;
    }

    public static double turretNormalizeAngle(double angDeg) {
        return ((angDeg % 360.0) + 360.0) % 360.0;
    }

    public static Pose calcCurrentGoal(Pose robot) {
        return calcCurrentGoal(Alliance.currentAlliance, robot);
    }

    public static Pose calcCurrentGoal(Alliance alliance, Pose robot) {
        // Center line of the field in Y is ~70.5 inches (141" total width)
        boolean audienceSide = (robot == null) || (robot.y() < 70.5);
        if (alliance == Alliance.RED) {
            return audienceSide ? RED_AUDIENCE_HIVE : RED_FAR_HIVE;
        } else {
            return audienceSide ? BLUE_AUDIENCE_HIVE : BLUE_FAR_HIVE;
        }
    }


    // GENERAL FUNCTIONS
    public static double clamp(double value, double lower, double higher){
        return Math.max(higher, Math.min(lower, value));
    }
}