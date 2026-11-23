package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name = "2")
public class aut02 extends LinearOpMode {
    Actuators actuator = new Actuators();
    private final shooter shooter =new shooter();
    intake intake = new intake();
    transfer transfer = new transfer();

    @Override
    public void runOpMode() {
        actuator.init(hardwareMap);
        intake.init(hardwareMap);
        transfer.init(hardwareMap);
        shooter.init(hardwareMap);
        waitForStart();
        ElapsedTime runtime = new ElapsedTime();

        if (opModeIsActive() && !isStopRequested()) {
            runtime.reset(); while (opModeIsActive() && !isStopRequested()) {
               /* if (runtime.seconds() > 0 && runtime.seconds() < 10) {
                    shooter.shooterMotor.setVelocity(1350);
                } else {
                    shooter.shooterMotor.setVelocity(0);
                }
                if (runtime.seconds() > 4 && runtime.seconds() < 10) {
                    intake.intakeMotor.setPower(0.7);
                    transfer.transferMotor.setPower(1);
                }
                else {
                    intake.intakeMotor.setPower(0);
                    transfer.transferMotor.setPower(0);

                }*/
                if (runtime.seconds()>16&&runtime.seconds()<16.3){
                    actuator.leftBack.setPower(1);
                    actuator.leftFront.setPower(1);
                    actuator.rightFront.setPower(1);
                    actuator.rightBack.setPower(1);
                }
                else {
                    actuator.rightBack.setPower(0);
                    actuator.leftFront.setPower(0);
                    actuator.leftBack.setPower(0);
                    actuator.rightFront.setPower(0);
                }




            }
        }
    }

}