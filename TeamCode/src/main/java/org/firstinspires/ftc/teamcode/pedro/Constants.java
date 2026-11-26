package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import java.util.OptionalDouble;

public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
    c.frontLeftName.set("LF");
    c.frontRightName.set("RF");
    c.backLeftName.set("LB");
    c.backRightName.set("RB");
    c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
    c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
    c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
    c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
});    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.encoderResolutionUnit.set(DistanceUnit.MM);
        c.ticksPerUnit.set(OptionalDouble.of(19.894));
        c.xPodOffset.set(-0.1);
        c.yPodOffset.set(-4.0);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.11831724643635456);
                Controller secondaryTranslationalForward = Controller.proportional(0.04371506106318214);
                Controller primaryTranslationalLateral = Controller.proportional(0.1873844381686629);
                Controller secondaryTranslationalLateral = Controller.proportional(0.06923354289891777);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.016223009707695215));
                c.brake.set(Controller.proportionalFeedforward(0.013789558251540933));

                c.headingFeedback.set(Controller.proportional(1.648327512202247));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.030625219194113602, 0.007079408513608548));

                c.linearBrakeCoefficients.set(Matrix.diag(0.04595385755522791, 0.04745402543369883));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0016133272183842967, 0.0013320237583975833));

                c.maxAchievableForwardVelocity.set(63.963474048071326);
                c.maxAchievableStrafeVelocity.set(57.55573219441734);
                c.naturalForwardDeceleration.set(43.04810354608866);
                c.naturalStrafeDeceleration.set(62.15568332840964);
            }
    );

    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}
