package org.firstinspires.ftc.teamcode.kotlin.mechanisms

import com.bylazar.configurables.annotations.Configurable
import dev.nextftc.hardware.actuators.NextMotor
import dev.nextftc.robot.Mechanism
import dev.nextftc.units.RotationsPerSecond
import dev.nextftc.units.radians
import dev.nextftc.units.rotationsPerSecond

@Configurable
class Index : Mechanism {
    companion object {
        @JvmField var kPIndex = 0.00
        @JvmField var kIIndex = 0.00
        @JvmField var kDIndex = 0.00
        @JvmField var kSIndex = 0.00
        @JvmField var kVIndex = 0.016
        @JvmField var kAIndex = 0.00
        @JvmField var targetRps = 0.00
        @JvmField var targetFeedRps = 10.00
    }

    private val motor = NextMotor("index", anglePerCount = (2.0 * Math.PI / (28.0)).radians).apply { direction = NextMotor.Direction.REVERSE }

    override fun periodic() {
        setIndexConstants()
    }

    fun stopMotor() = instant {
        targetRps = 0.00
        motor.setVelocitySetpoint(targetRps.rotationsPerSecond)
        motor.update()
    }

    fun feed() = instant {
        targetRps = targetFeedRps
        motor.setVelocitySetpoint(targetRps.rotationsPerSecond)
        motor.update()
    }

    fun getCurrentSpeed(): Double {
        return motor.encoderVelocity.into(RotationsPerSecond)
    }

    fun getTargetSpeed(): Double {
        return targetRps
    }

    fun setIndexConstants() {
        motor.velocityConstants.apply {
            kP = kPIndex
            kI = kIIndex
            kD = kDIndex
            kS = kSIndex
            kA = kAIndex
            kV = kVIndex
        }
        motor.direction = NextMotor.Direction.REVERSE
    }
}
