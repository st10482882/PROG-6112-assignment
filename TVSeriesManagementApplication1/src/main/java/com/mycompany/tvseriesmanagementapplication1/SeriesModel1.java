/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tvseriesmanagementapplication1;

/**
 *
 * @author lab_services_student
 */
public class SeriesModel1 {
    
 //Private fields for information hiding
    private String seriesId;
    private String seriesName;
    private int seriesAge;
    private int seriesNumberOfEpisodes;

    //Constructor to initialize object with all values
    public SeriesModel1(String seriesId, String seriesName, int seriesAge, int seriesNumberOfEpisodes) {
        this.seriesId = seriesId;
        this.seriesName = seriesName;
        this.seriesAge = seriesAge;
        this.seriesNumberOfEpisodes = seriesNumberOfEpisodes;
    }

    //Default constructor (optional but good practice)
    public SeriesModel1() {
        // Empty constructor for flexibility
    }

    //Getters and Setters for encapsulation

    public String getSeriesId() {
        return seriesId; 
     }
    
    public void setSeriesId(String seriesId) {
        this.seriesId = seriesId; 
    }

    public String getSeriesName() {
        return seriesName;
    }
    public void setSeriesName(String seriesName) {
        this.seriesName = seriesName;
    }

    public int getSeriesAge() {
        return seriesAge; 
    }
    public void setSeriesAge(int seriesAge) { 
        this.seriesAge = seriesAge;
    }

    public int getSeriesNumberOfEpisodes() { 
        return seriesNumberOfEpisodes; 
    }
    public void setSeriesNumberOfEpisodes(int seriesNumberOfEpisodes) { 
        this.seriesNumberOfEpisodes = seriesNumberOfEpisodes; 
    }
    // toString method for easy printing
    @Override
    public String toString() {
        return "Series ID: " + seriesId +
               "\nSeries Name: " + seriesName +
               "\nAge Restriction: " + seriesAge +
               "\nNumber of Episodes: " + seriesNumberOfEpisodes;
    }
}
    
/*Reference List:
- Eckel, B. (2006). Thinking in Java. 4th ed. Prentice Hall.
- Schildt, H. (2018). Java: A Beginner's Guide. 8th ed. McGraw-Hill Education.
- Oracle Corporation. (2022). Java Tutorials. Retrieved from https://docs.oracle.com/javase/tutorial/
*/    
    

