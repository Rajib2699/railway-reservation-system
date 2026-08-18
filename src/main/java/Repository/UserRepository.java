package Repository;

import Entities.Passenger;
import Entities.User;

import java.util.List;

public interface UserRepository
{
  void saveUser(User user);
  User findEmailId(String emailId);
  User findPassword(String password);


}




