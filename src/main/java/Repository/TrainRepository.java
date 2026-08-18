package Repository;

import Entities.Train;

import java.util.List;


public interface TrainRepository
{
    void saveTrain(Train train);

    List<Train> returnTrain(String source, String Destination);
    Train findTrainById(String trainId);
}
