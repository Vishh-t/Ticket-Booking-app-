package org.example.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entities.Ticket;
import org.example.entities.Train;
import org.example.entities.User;
import org.example.utils.UserServiceUtil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class UserBookingServices
{

    private User user;

    private List<User> usersList;

    private ObjectMapper objectMapper = new ObjectMapper();

    private static final String USER_FILE_PATH = "app/src/main/java/org/example/localDb/Users.json";

    public UserBookingServices(User user1) throws IOException
    {
        this.user = user1;
        loadUserListFromFIle();
    }

    public UserBookingServices() throws IOException
    {
        loadUserListFromFIle();
    }

    private void saveUserListToFile() throws IOException
    {
        File usersFile = new File(USER_FILE_PATH);
        objectMapper.writeValue(usersFile, usersList);
    }

    private void loadUserListFromFIle() throws IOException
    {
        File usersFile = new File(USER_FILE_PATH);
        if (!usersFile.exists())
        {
            this.usersList = new ArrayList<>();
            usersFile.getParentFile().mkdirs(); // Create directories if needed
            objectMapper.writeValue(usersFile, usersList);
            return;
        }
        this.usersList = objectMapper.readValue(usersFile, new TypeReference<List<User>>()
        {
        });

    }

    public Boolean loginUser()
    {
        Optional<User> foundUser = usersList.stream().filter(storedUser ->
        {
            return storedUser.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword()
                    , storedUser.getHashPassword());
        }).findFirst();
        if (foundUser.isPresent())
        {
            this.user = foundUser.get();
            return true;
        }

        return false;
    }

    public Boolean signUp(User newUser)
    {
        try
        {
            usersList.add(newUser);
            saveUserListToFile();
            return Boolean.TRUE;
        } catch (IOException ex)
        {
            return Boolean.FALSE;
        }
    }

    public void fetchBookings()
    {
        if (user == null)
        {
            System.out.println("Please login first!");
            return;
        }

        if (user.getTicketsBooked() == null || user.getTicketsBooked().isEmpty())
        {
            System.out.println("No bookings found.");
            return;
        }

        System.out.println("\n=== Your Bookings ===");
        user.printTickets();
    }


    public boolean cancelBooking(String ticketId) throws IOException
    {
        if (user == null || user.getTicketsBooked() == null)
        {
            return false;
        }


        Ticket ticketToCancel = null;
        for (Ticket ticket : user.getTicketsBooked())
        {
            if (Objects.equals(ticket.getTicketId(), ticketId))
            {
                ticketToCancel = ticket;
                break;
            }
        }

        if (ticketToCancel == null)
        {
            System.out.println("No ticket found with ID " + ticketId);
            return false;
        }


        try
        {
            TrainServices trainService = new TrainServices();

            // Find the train by ID
            List<Train> allTrains = trainService.getAllTrains();

            Train trainToUpdate = null;

            for (Train t : allTrains)
            {
                if (t.getTrainId().equals(ticketToCancel.getTrainId()))
                {
                    trainToUpdate = t;
                    break;
                }
            }

            if (trainToUpdate != null)
            {
                // Release the seat (set back to 0)
                List<List<Integer>> seats = trainToUpdate.getSeats();
                int row = ticketToCancel.getSeatRow();
                int seatNum = ticketToCancel.getSeatNumber();

                if (row >= 0 && row < seats.size() &&
                        seatNum >= 0 && seatNum < seats.get(row).size())
                {
                    seats.get(row).set(seatNum, 0);
                    trainService.updateTrain(trainToUpdate);
                    System.out.println("Seat released: Row " + row + ", Seat " + seatNum);
                }
            }
        } catch (IOException ex)
        {
            System.err.println("Warning: Could not release seat in train: " + ex.getMessage());
            // Continue with cancellation even if seat release fails
        }


        boolean removed = user.getTicketsBooked().removeIf(ticket ->
                Objects.equals(ticket.getTicketId(), ticketId)
        );

        if (removed)
        {
            updateUserInList(user);
            saveUserListToFile();
            System.out.println("Ticket with ID " + ticketId + " has been canceled.");
            return true;
        }

        return false;
    }

    public List<Train> getTrains(String boarding, String destination)
    {
        try
        {
            TrainServices trainService = new TrainServices();
            return trainService.searchTrains(boarding, destination);
        } catch (IOException ex)
        {
            System.out.println("no trains found ");
            return new ArrayList<>();
        }

    }

    public List<List<Integer>> fetchSeats(Train train)
    {
        return train.getSeats();
    }

    public Boolean bookTrainSeat(Train train, int row, int seat, String boarding, String destination, String date)
    {
        try
        {
            TrainServices trainService = new TrainServices();
            List<List<Integer>> seats = train.getSeats();

            if (row >= 0 && row < seats.size() && seat >= 0 && seat < seats.get(row).size())
            {
                if (seats.get(row).get(seat) == 0)
                {
                    // Book the seat
                    seats.get(row).set(seat, 1);
                    trainService.updateTrain(train);

                    // CREATE TICKET
                    Ticket newTicket = new Ticket(
                            java.util.UUID.randomUUID().toString(),  // ticketId
                            user.getUserId(),                         // userId
                            boarding,                                 // boarding station
                            destination,                              // destination
                            date,                                     // travel date
                            train.getTrainId(),   // ← Just pass the ID string
                            train.getTrainNo(),
                            row,
                            seat
                    );

                    // Add ticket to user
                    if (user.getTicketsBooked() == null)
                    {
                        user.setTicketsBooked(new ArrayList<>());
                    }
                    user.getTicketsBooked().add(newTicket);

                    // Update user in list and save
                    updateUserInList(user);
                    saveUserListToFile();

                    System.out.println("✓ Seat booked successfully!");
                    System.out.println("Ticket ID: " + newTicket.getTicketId());
                    return true;
                } else
                {
                    System.out.println("✗ This seat is already booked");
                    return false;
                }
            } else
            {
                System.out.println("✗ This seat does not exist");
                return false;
            }
        } catch (IOException ex)
        {
            System.out.println("✗ Unable to book seats at the moment...");
            ex.printStackTrace();
            return false;
        }
    }

    private void updateUserInList(User updatedUser)
    {
        for (int i = 0; i < usersList.size(); i++)
        {
            if (usersList.get(i).getUserId().equals(updatedUser.getUserId()))
            {
                usersList.set(i, updatedUser);
                return;
            }
        }
    }


}
