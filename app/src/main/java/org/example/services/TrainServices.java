package org.example.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entities.Train;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class TrainServices
{

    private List<Train> trainList;
    private ObjectMapper objectMapper = new ObjectMapper();
    private static final String TRAIN_DB_PATH = "app/src/main/java/org/example/localDb/trains.json";
    Scanner scanner = new Scanner(System.in);

    public TrainServices() throws IOException
    {
        File trains = new File(TRAIN_DB_PATH);
        trainList = objectMapper.readValue(trains, new TypeReference<List<Train>>()
        {
        });
    }

    public List<Train> searchTrains(String boarding, String destination
    )
    {
        List<Train> reqTrains = new ArrayList<>();
        for (int i = 0; i < trainList.size(); i++)
        {
            if (validTrain(trainList.get(i), boarding, destination))
            {
                reqTrains.add(trainList.get(i));
            }
        }

        return reqTrains;
    }


    private boolean validTrain(Train train, String boarding, String destination)
    {
        List<String> orderOfStations = train.getStations();

        int boardingIdx = -1;
        int destinationIdx = -1;

        for (int i = 0; i < orderOfStations.size(); i++)
        {
            if (boarding.equalsIgnoreCase(orderOfStations.get(i)))
            {
                boardingIdx = i;
            }

            if (destination.equalsIgnoreCase(orderOfStations.get(i)))
            {
                destinationIdx = i;
            }

            if (destinationIdx != -1 && boardingIdx != -1)
            {
                break;
            }
        }


        if (boardingIdx == -1 || destinationIdx == -1 || destinationIdx <= boardingIdx)
        {
            return false;
        }
        return true;

    }

    private void saveTrainListToFile()
    {
        try
        {
            objectMapper.writeValue(new File(TRAIN_DB_PATH), trainList);
        } catch (IOException ex)
        {
            System.out.println("the following error Occurred : ");
            ex.printStackTrace(); // we can handle the error as per our app , this is suitable for now
        }
    }


    public void updateTrain(Train updatedTrain)
    {
        int index = -1;
        for (int i = 0; i < trainList.size(); i++)
        {
            if (trainList.get(i).getTrainId().equalsIgnoreCase(updatedTrain.getTrainId()))
            {
                index = i;
                break;
            }
        }
        if (index != -1)
        {
            trainList.set(index, updatedTrain);
            saveTrainListToFile();
        } else
        {

            System.out.println("Train not Found ...do you want to add it ? ");
            String choice;
            choice = scanner.next();
            if (choice.equalsIgnoreCase("yes"))
            {
                addTrain(updatedTrain);
                saveTrainListToFile();

            } else
            {
                System.out.println("Exiting ...");
                return;
            }
        }

    }

    public void addTrain(Train newTrain)
    {
        int index = -1;
        for (int i = 0; i < trainList.size(); i++)
        {
            if (trainList.get(i).getTrainId().equalsIgnoreCase(newTrain.getTrainId()))
            {
                index = i;
                break;
            }
        }

        if (index != -1)
        {
            System.out.print("this Train already exists , do you want to update it ?(default -> no ) :  ");
            String choice;
            choice = scanner.next();
            if (choice.equalsIgnoreCase("yes"))
            {
                updateTrain(newTrain);
                return;
            } else
            {
                System.out.println("List not Updated ...");
            }
        } else
        {
            trainList.add(newTrain);
            saveTrainListToFile();
            return;
        }
    }

    public List<Train> getAllTrains()
    {
        return new ArrayList<>(trainList);
    }


}
