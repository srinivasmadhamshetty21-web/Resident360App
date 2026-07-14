package base;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import pages.LoginPage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class StartAppium {

    private static AppiumDriverLocalService service;

    public static void startServer() {

    	 try {

             ProcessBuilder builder = new ProcessBuilder(
                     "cmd.exe",
                     "/C",
                     "appium"
             );

             builder.redirectErrorStream(true);

             Process process = builder.start();

             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(process.getInputStream()));

             String line;

             while ((line = reader.readLine()) != null) {
                 System.out.println(line);

                 if (line.contains("Appium REST http interface listener started")) {
                     System.out.println("Appium Server Started");
                     break;
                 }
             }

         } catch (Exception e) {
             e.printStackTrace();
         }
    }
}