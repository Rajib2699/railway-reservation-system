package DTO;

import java.time.LocalDate;

public class SearchTrainRequest {
    private String source;
    private String destination;
     private LocalDate travelDate;
     SearchTrainRequest(String source,String destination,LocalDate travelDate)
     {
         this.source=source;
         this.destination=destination;
         this.travelDate=travelDate;
     }


}