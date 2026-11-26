package org.firstinspires.ftc.teamcode.kotlin.opmodes.teleop

import com.pedropathing.math.Pose
import dev.nextftc.robot.opmode.NextOpMode
import dev.nextftc.robot.opmode.NextTeleop
import dev.nextftc.robot.triggers.CommandGamepad
import org.firstinspires.ftc.teamcode.kotlin.Robot
import org.firstinspires.ftc.teamcode.pedro.Constants
import com.bylazar.telemetry.PanelsTelemetry

@NextTeleop(name = "Next Teleop")
class NextTeleop(val robot: Robot): NextOpMode(robot) {
    val driver = CommandGamepad(gamepad1)
    val coDriver = CommandGamepad(gamepad2)
    val panelsTelemetry = PanelsTelemetry.telemetry

    init {
        robot.chasis.gamepad = gamepad1
        robot.chasis.isAuto = false
        robot.chasis.follower = Constants.create(hardwareMap)
    }

    override fun start() {
        //Telemetry.log("Start")
        robot.chasis.follower.setPose(Pose(0.0, 0.0, 0.0))

        driver.x.run { robot.chasis.isFieldCentric = !robot.chasis.isFieldCentric }

        driver.a.whileTrue(robot.chasis.holdPose(Pose(0.0, 0.0, 0.0)))
        driver.b.whileTrue(robot.chasis.holdPose(Pose(12.0, 12.0, Math.toRadians(90.0))))

        coDriver.a.whileTrue(robot.outtake.shoot())
        coDriver.a.whileFalse(robot.outtake.float())
        robot.outtake.setHood(gamepad2).schedule()
        coDriver.b.whileTrue(robot.index.feed())
        coDriver.b.whileFalse(robot.index.stopMotor())
        coDriver.x.whileTrue(robot.intake.intake())
        coDriver.x.whileFalse(robot.intake.stopMotor())
    }

    override fun periodic() {
        panelsTelemetry.addData("shooter target", robot.outtake.getTargetSpeed())
        panelsTelemetry.addData("shooter current", robot.outtake.getCurrentSpeed())
        panelsTelemetry.addData("intake target", robot.intake.getTargetSpeed())
        panelsTelemetry.addData("intake current", robot.intake.getCurrentSpeed())
        panelsTelemetry.addData("index target", robot.index.getTargetSpeed())
        panelsTelemetry.addData("index current", robot.index.getCurrentSpeed())
        panelsTelemetry.update()
    }

    override fun end() {
       robot.outtake.stopMotor()
        robot.intake.stopMotor()
        robot.index.stopMotor()
    }
}