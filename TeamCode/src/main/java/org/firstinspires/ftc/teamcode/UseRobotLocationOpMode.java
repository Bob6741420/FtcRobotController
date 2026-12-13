package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class UseRobotLocationOpMode extends OpMode {
    RobotLocationPractice robotLocationPractice = new RobotLocationPractice(0);

    @Override
    public void init() {
        robotLocationPractice.setAngle(0);

    }

    @Override
    public void loop() {
        if (gamepad2.a){
            robotLocationPractice.turnRobot(0.2);
        } else if (gamepad2.b) {
            robotLocationPractice.turnRobot(-0.2);
        } else if (gamepad2.x) {
            robotLocationPractice.turnRobot(0.3);

        }

        telemetry.addData("Heading", robotLocationPractice.getHeading());

    }



}
