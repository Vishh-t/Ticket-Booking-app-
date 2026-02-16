package org.example.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class Ticket
{

    @JsonProperty("ticket_id")
    private String ticketId;

    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("boarding_station")
    private String boardingStation;

    @JsonProperty("destination_station")
    private String destinationStation;

    @JsonProperty("date_of_travel")
    private String dateOfTravel;

    @JsonProperty("train_id")
    private String trainId;

    @JsonProperty("train_no")
    private String trainNo;

    @JsonProperty("seat_row")
    private int seatRow;

    @JsonProperty("seat_number")
    private int seatNumber;

    public Ticket()
    {
    }

    public Ticket(String ticketId, String userID, String boardingStation, String destinationStation, String dateOfTravel, String trainId, String trainNo, int seatRow, int seatNumber)
    {
        this.ticketId = ticketId;
        this.userId = userID;
        this.boardingStation = boardingStation;
        this.destinationStation = destinationStation;
        this.dateOfTravel = dateOfTravel;
        this.trainId = trainId;
        this.trainNo = trainNo;
        this.seatRow = seatRow;
        this.seatNumber = seatNumber;
    }


    public String getTicketId()
    {
        return ticketId;
    }

    public void setTicketId(String ticketId)
    {
        this.ticketId = ticketId;
    }

    public String getUserId()
    {
        return userId;
    }

    public void setUserId(String userId)
    {
        this.userId = userId;
    }

    public String getBoardingStation()
    {
        return boardingStation;
    }

    public void setBoardingStation(String boardingStation)
    {
        this.boardingStation = boardingStation;
    }

    public String getDestinationStation()
    {
        return destinationStation;
    }

    public void setDestinationStation(String destinationStation)
    {
        this.destinationStation = destinationStation;
    }

    public String getDateOfTravel()
    {
        return dateOfTravel;
    }

    public void setDateOfTravel(String dateOfTravel)
    {
        this.dateOfTravel = dateOfTravel;
    }

    public String getTrainId()
    {
        return trainId;
    }

    public void setTrainId(String trainId)
    {
        this.trainId = trainId;
    }

    public String getTrainNo()
    {
        return trainNo;
    }

    public void setTrainNo(String trainNo)
    {
        this.trainNo = trainNo;
    }

    public int getSeatRow()
    {
        return seatRow;
    }

    public void setSeatRow(int seatRow)
    {
        this.seatRow = seatRow;
    }

    public int getSeatNumber()
    {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber)
    {
        this.seatNumber = seatNumber;
    }

    @JsonIgnore
    public String getTicketInfo()
    {
        return String.format("Ticket ID: %s | User: %s | Train: %s | %s → %s | Date: %s",
                ticketId, userId, trainNo, boardingStation, destinationStation, dateOfTravel);
    }

}
