
package com.Weather.app;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class weatherService {

    	 public static void getWeather(String city) {

    		 double lat = 0;
    	        double lon = 0;

    	        if(city.equalsIgnoreCase("Hyderabad")) {
    	            lat = 17.38;
    	            lon = 78.48;
    	        }
    	        else if(city.equalsIgnoreCase("Vijayawada")) {
    	            lat = 16.50;
    	            lon = 80.64;
    	        }
    	        else if(city.equalsIgnoreCase("Visakhapatnam")) {
    	            lat = 17.68;
    	            lon = 83.22;
    	        }
    	        else {
    	            System.out.println("City not supported!");
    	            return;
    	        }

    	        try {

    	            String apiUrl =
    	            "https://api.open-meteo.com/v1/forecast?latitude="
    	            + lat +
    	            "&longitude=" + lon +
    	            "&current_weather=true";

    	            URL url = new URL(apiUrl);

    	            HttpURLConnection con =
    	            (HttpURLConnection) url.openConnection();

    	            con.setRequestMethod("GET");

    	            BufferedReader br =
    	            new BufferedReader(
    	            new InputStreamReader(con.getInputStream()));

    	            String line;
    	            StringBuilder response = new StringBuilder();

    	            while((line = br.readLine()) != null) {
    	                response.append(line);
    	            }

    	            br.close();

    	            String json = response.toString();

    	            String temp =
    	            json.split("\"temperature\":")[1].split(",")[0];

    	            String wind =
    	            json.split("\"windspeed\":")[1].split(",")[0];

    	            String time =
    	            json.split("\"time\":\"")[1].split("\"")[0];

    	            System.out.println("\n--------------------------");
    	            System.out.println("     WEATHER REPORT");
    	            System.out.println("--------------------------");
    	            System.out.println("City        : " + city);
    	            System.out.println("Temperature : " + temp + " °C");
    	            System.out.println("Wind Speed  : " + wind + " km/h");
    	            System.out.println("Time        : " + time);
    	            System.out.println("--------------------------");

    	        } catch(Exception e) {
    	            System.out.println("Error fetching weather data!");
    	        }
    	    }
    	}