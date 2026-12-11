package com.example.meepmeeptesting;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class MeepMeepTesting {
    public static void main(String[] args) {
        MeepMeep meepMeep = new MeepMeep(900);
        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(50, 50, Math.toRadians(180), Math.toRadians(180), 12.5)
                .build();
        myBot.runAction(myBot.getDrive().actionBuilder(new Pose2d(-63, 14, Math.toRadians(180)))
               /* .splineToLinearHeading(new Pose2d(40, 11 ,Math.toRadians(-180)),Math.toRadians(180))
                .splineToLinearHeading(new Pose2d(69, 11 ,Math.toRadians(-180)),Math.toRadians(180))
*/

                 .strafeToLinearHeading(new Vector2d(-43,13.27), Math.toRadians(0))
              .strafeToLinearHeading(new Vector2d(-43,89), Math.toRadians(180))
               . strafeToLinearHeading(new Vector2d(-60,89), Math.toRadians(180))
          //      . strafeToLinearHeading(new Vector2d(-50,89), Math.toRadians(180))

                //. strafeToLinearHeading(new Vector2d(-60,89), Math.toRadians(180))
             // .splineToLinearHeading(new Pose2d(0, 50,Math.toRadians(14)), Math.toRadians(32))
        //      .splineToConstantHeading(new Vector2d(30, 50), Math.toRadians(0))
           //          .splineToLinearHeading(new Pose2d(45, 11 ,Math.toRadians(-180)),Math.toRadians(180))
             //   .splineToLinearHeading(new Pose2d(69, 11 ,Math.toRadians(-180)),Math.toRadians(180))
               .splineToSplineHeading(new Pose2d(20, 58 ,Math.toRadians(0)),Math.toRadians(90))




                .build());
                //.strafeToLinearHeading(new Vector2d(-43,13.27), Math.toRadians(0))
             //   .strafeToLinearHeading(new Vector2d(-43,89), Math.toRadians(180))
      //  .splineToConstantHeading(new Vector2d(40, 10), 0)
              //  .splineToConstantHeading(new Vector2d(63, 13), 0)
             //   .build());

                //.strafeToLinearHeading(new Vector2d(-43,13.27), Math.toRadians(0))



          //     .strafeToLinearHeading(new Vector2d(-43,89), Math.toRadians(180))



             //   . strafeToLinearHeading(new Vector2d(-60,89), Math.toRadians(180))
           //     .build());


        Image fieldImage;
        // Look for the image bundled with the simulator.
        // This works regardless of the student's username or project location.
        try (java.io.InputStream imageStream =
                     MeepMeepTesting.class.getResourceAsStream("/biobuzz.png")) {
            if (imageStream == null) {
                throw new IOException("biobuzz.png is missing from src/main/resources.");
            }
            fieldImage = ImageIO.read(imageStream);
            if (fieldImage == null) {
                throw new IOException("biobuzz.png could not be read as an image.");
            }
        } catch (IOException e) {
            throw new RuntimeException("Could not load the BIOBUZZ field image.", e);
        }
        // Display the field and start the simulation.
        meepMeep.setBackground(fieldImage)
                .setDarkMode(true)
                .setBackgroundAlpha(1.0f)
                .addEntity(myBot)
                .start();
    }
}


