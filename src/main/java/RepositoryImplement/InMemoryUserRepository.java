package RepositoryImplement;

import Entities.User;
import Repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class InMemoryUserRepository implements UserRepository
{
List <User>userDetails=new ArrayList<>();
    @Override
    public void saveUser(User user) {
    userDetails.add(user);
    System.out.println("You have successfully Signup");
    }

    @Override
    public User findEmailId(String emailId) {
        for(User findUser :userDetails)
        {
            if(Objects.equals(emailId, findUser.getEmailId()))
            {
                return findUser;
            }
        }
        return null;
    }

    @Override
    public User findPassword(String password) {
        for(User findUser:userDetails)
        {
            if(Objects.equals(password,findUser.getPassword()))
            {
                return findUser;
            }
        }
        return null;
    }


}
