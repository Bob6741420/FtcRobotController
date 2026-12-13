package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ArcadeDrive {
    private DcMotor leftMotor, rightMotor;

    public void init (HardwareMap hwMap){
        leftMotor = hwMap.get(DcMotor.class,"left weel");
        rightMotor = hwMap.get(DcMotor.class,"rite weel");

        leftMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        rightMotor.setDirection(DcMotorSimple.Direction.REVERSE);

    }

    public void drive(double throttle, double spin){
        double leftPower = 0.5 * (throttle + spin); //.5 temp mitigation for chain snap
        double rightPower = 0.5*(throttle - spin); //.5 temp mitigation for chain snap
        double largest = Math.max(Math.abs(rightPower), Math.abs(leftPower));
        if (largest > 0.5){
            leftPower /= largest;
            rightPower /= largest;
        }

        leftMotor.setPower(leftPower);
        rightMotor.setPower(rightPower);
    }
}
