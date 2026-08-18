package RepositoryImplement;

import Entities.Seat;
import Entities.Train;
import Repository.TrainRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class InMemoryTrainRepository implements TrainRepository
{
    public List<Train> saveTrain=new ArrayList<Train>();
    @Override
    public void saveTrain(Train train) {
        saveTrain.add(train);
    }

    @Override
    public List<Train> returnTrain(String source, String Destination) {
        List <Train>searchedTrain=new ArrayList<>();
       for(Train findTrain:saveTrain)
       {
           if(Objects.equals(findTrain.getSource(), source) && Objects.equals(findTrain.getDestination(), Destination))
           {
               searchedTrain.add(findTrain);
           }

       }
        return searchedTrain;
    }

    @Override
    public Train findTrainById(String trainId) {
        List<Seat>seats=new ArrayList<>();
        for(Train train:saveTrain)
        {
            if(Objects.equals(train.getTrainId(), trainId))
            {
                return train;
            }

        }
        return null;
    }

}
