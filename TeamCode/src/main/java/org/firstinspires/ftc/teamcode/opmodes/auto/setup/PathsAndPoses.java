package org.firstinspires.ftc.teamcode.opmodes.auto.setup;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class PathsAndPoses {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    public final Pose startingPose = poseFactory.of(56, 8, 180);
    private final Pose path1Pose = poseFactory.of(9.0106, 47.3484, 180);
    private final Pose path1Control1 = poseFactory.of(40.1313, 44.4165, 0);
    private final Pose point2Start = poseFactory.of(9.0106, 47.3484, 180);
    private final Pose point2 = poseFactory.of(26.3287, 110.4031, 90);
    private final Pose point2Control1 = poseFactory.of(32.542, 45.0947, 0);
    private final Pose point3 = poseFactory.of(45.5811, 129.6164, 90);
    private final Pose point4 = poseFactory.of(9.7643, 119.3342, 90);
    private final Pose point4Control1 = poseFactory.of(51.0107, 117.7202, 0);

    // Leave Auto Close Poses and Paths
    public final Pose leaveAutoStart = poseFactory.of(30.9981, 133.1867, 90);
    private final Pose leaveAutoPath1Pose = poseFactory.of(9.8972, 120.0489, 0);

    public Path path1() {
        return Paths.curve(startingPose, path1Control1, path1Pose).linear(startingPose, path1Pose);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point2, point3).constant(point3);
    }

    public Path path4() {
        return Paths.curve(point3, point4Control1, point4).constant(point4);
    }

    public Path leaveAutoPath1() {
        return Paths.line(leaveAutoStart, leaveAutoPath1Pose).constant(leaveAutoPath1Pose);
    }
}
