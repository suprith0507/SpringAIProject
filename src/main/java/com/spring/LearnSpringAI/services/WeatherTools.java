package com.spring.LearnSpringAI.services;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

@Service
public class WeatherTools {
    @Tool(name = "weather_details_tool",description = "this service returns the weather of a given city")
    public  String getWeatherDetails(
            @ToolParam(description = "This method uses this cityname param to give you the temperature of that city")
            String cityName)
    {
        switch (cityName){
            case "London": return "The temperature in London is minus 6 degrees today";
            case "Delhi": return "The temperature in Delhi is 20 degrees today";
            case "Pune": return "The temperature in Pune is 35 degrees today";
            default:return "Could n't find the temperature of the given city";
        }
    }
}
