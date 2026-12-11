

//Auto Template that you can use to program your auto
// NOTE: THIS CODE RUNS ON ODOMETRY, you must have your odometry tuned

package org.firstinspires.ftc.teamcode;

import android.app.Notification;

import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.obmity.MecanumDrive;

@Autonomous
public class autored1 extends LinearOpMode {

    //Include all of your actuators
    Actuators actuator = new Actuators();

    private final shooter shooter =new shooter();
    intake intake = new intake();
    transfer transfer = new transfer();

    @Override
    public void runOpMode() throws InterruptedException {
        //Include all of your motors hardware
        actuator.init(hardwareMap);
        intake.init(hardwareMap);
        transfer.init(hardwareMap);
        shooter.init(hardwareMap);

        //TODO: Set up Robot starting position here!!!
        MecanumDrive drive = new MecanumDrive(hardwareMap,
                new Pose2d(-63.6, 13.27, Math.toRadians(0) ) );

        //TODO: Put your Odometry trajectory paths here!!!
        //Separate your paths by action (linearSlide movements, intake movements, servo movements, etc.)
        Action trajectory1 = drive.actionBuilder(new Pose2d(-63, 13.2, Math.toRadians(0) ))
                .strafeToLinearHeading(new Vector2d(-43,13.27), Math.toRadians(0))
                .build();

        //TODO: Your trajectory 2 starting pose must match where the end of your trajectory 1 should be
        Action trajectory2 = drive.actionBuilder(new Pose2d(-43, 13.27, Math.toRadians(90) ))
                .strafeToLinearHeading(new Vector2d(-43,89), Math.toRadians(180))
                .build();

        //TODO: Your trajectory 3 starting pose must match where the end of your trajectory 2 should be
        Action trajectory3 = drive.actionBuilder(new Pose2d(-43, 89, Math.toRadians(180) ))
                . strafeToLinearHeading(new Vector2d(-60,89), Math.toRadians(180))
                .build();

        Action trajectory4 = drive.actionBuilder(new Pose2d(-60, 89, Math.toRadians(180) ))
                .splineToConstantHeading(new Vector2d(30, 50), Math.toRadians(0))
                .build();

        Action trajectory5 = drive.actionBuilder(new Pose2d(-60, 89, Math.toRadians(180) ))
                .splineToConstantHeading(new Vector2d(30, 50), Math.toRadians(0))
                .build();

        Action trajectory6 = drive.actionBuilder(new Pose2d(-60, 89, Math.toRadians(180) ))
                .splineToLinearHeading(new Pose2d(45, 11 ,Math.toRadians(-180)),Math.toRadians(180))
                .build();
        Action trajectory7 = drive.actionBuilder(new Pose2d(-60, 89, Math.toRadians(180) ))
                .splineToLinearHeading(new Pose2d(69, 11 ,Math.toRadians(-180)),Math.toRadians(180))
                .build();

        Action trajectory8 = drive.actionBuilder(new Pose2d(-60, 89, Math.toRadians(180) ))
                .splineToSplineHeading(new Pose2d(20, 58 ,Math.toRadians(0)),Math.toRadians(90))
                .build();


        Action trajectory9 = drive.actionBuilder(new Pose2d(-60, 89, Math.toRadians(180) ))
                . splineToSplineHeading(new Pose2d(20, 38 ,Math.toRadians(90)),Math.toRadians(90))
                .build();


        Action action1 = packet -> {
            shooter.shooterMotor.setVelocity(1350);
            return false;
        };


        Action action2 = packet -> {
            shooter.shooterMotor.setVelocity(1350);
            intake.intakeMotor.setPower(1);
            transfer.transferMotor.setPower(1);
            return false;
        };
        Action action3 = packet -> {
            shooter.shooterMotor.setVelocity(0);
            intake.intakeMotor.setPower(0);
            transfer.transferMotor.setPower(0);
            return false;
        };
        Action action4 = packet -> {
            intake.intakeMotor.setPower(-1);
            return false;
        };

        Action action5 = packet -> {
            intake.intakeMotor.setPower(1);
            transfer.transferMotor.setPower(-0.5);
            return false;
        };
        Action action6 = packet -> {
            intake.intakeMotor.setPower(0.5);
            transfer.transferMotor.setPower(-0.3);
            return false;
        };
        Action action7 = packet -> {
            intake.intakeMotor.setPower(0);
            transfer.transferMotor.setPower(0);
            return false;
        };
        //Create more trajectories as needed

        while (!isStarted() && !isStopRequested()) {
            //include all of your hardware configurations
            actuator.init(hardwareMap);
            intake.init(hardwareMap);
            transfer.init(hardwareMap);
            shooter.init(hardwareMap);
        }

        waitForStart();

        if (opModeIsActive() && !isStopRequested()) {
            //Run your trajectory here when the code starts
            Actions.runBlocking(action1);
            sleep(6000);
            Actions.runBlocking(action2);
            sleep(5000);
            Actions.runBlocking(action3);
            Actions.runBlocking(new SequentialAction(trajectory1,action4));
            Actions.runBlocking(new SequentialAction(trajectory2,action4));
            Actions.runBlocking(new SequentialAction(trajectory3,action5));
            Actions.runBlocking(action5);
            sleep(6000);
            Actions.runBlocking(new SequentialAction(trajectory4,action6));
            Actions.runBlocking(new SequentialAction(trajectory5,action6));
            Actions.runBlocking(new SequentialAction(trajectory6,action6));
            Actions.runBlocking(new SequentialAction(trajectory7,action6));
            Actions.runBlocking(action1);
            sleep(6000);
            Actions.runBlocking(action2);
            sleep(5000);
            Actions.runBlocking(action3);
            Actions.runBlocking(new SequentialAction(trajectory8,action4));
            Actions.runBlocking(new SequentialAction(trajectory9,action4));
            Actions.runBlocking(action3);









            //...
            //...
        }
    }

}