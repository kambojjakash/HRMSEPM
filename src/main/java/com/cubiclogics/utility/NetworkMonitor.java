package com.cubiclogics.utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v141.network.Network;
import org.openqa.selenium.devtools.v141.network.model.Response;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class NetworkMonitor {

	private DevTools devTools;

	// Constructor → session created once
	  public NetworkMonitor(WebDriver driver) {

	        if (driver instanceof ChromeDriver) {

	            devTools = ((ChromeDriver) driver).getDevTools();

	        } 
	        else if (driver instanceof EdgeDriver) {

	            devTools = ((EdgeDriver) driver).getDevTools();

	        } 
	        else {

	            throw new RuntimeException("DevTools not supported for this browser");
	        }

	        devTools.createSession();

	        devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
	    }

	public int verifyNetworkCall(String apiName) {

		AtomicInteger statusCode = new AtomicInteger(-1);

		devTools.addListener(Network.responseReceived(), response -> {

			Response res = response.getResponse();

			if (res.getUrl().contains(apiName)) {

				statusCode.set(res.getStatus().intValue());

				System.out.println("API Triggered: " + apiName);
				System.out.println("Status Code: " + res.getStatus());
			}
		});

		// Wait until API response captured (max 10 sec)
		long start = System.currentTimeMillis();

		while (statusCode.get() == -1 && System.currentTimeMillis() - start < 10000) {
			try {
				Thread.sleep(200);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		return statusCode.get();
	}
}