package Services;

import Entities.Passenger;
import Entities.User;
import Enums.Gender;
import RepositoryImplement.InMemoryUserRepository;
import Utilities.ValidationUtils;

import java.util.Objects;

public class UserServices {
    private final InMemoryUserRepository inMemoryUserRepository;

    public UserServices() {
        this.inMemoryUserRepository = new InMemoryUserRepository();
    }


    public void signup(
            String name,
            int age,
            String emailId,
            String password,
            Gender gender) {
     if(!ValidationUtils.isValidName(name))
     {
         System.out.println("Enter valid name");
         return ;
     }
        if(!ValidationUtils.isValidEmail(emailId))
        {
            System.out.println(emailId);
            System.out.println("Wrong EmailID.Please enter correct Email ID");
            return;
        }
        if(!ValidationUtils.isValidPassword(password))
        {
            System.out.println("Enter password more than 8 characters");
            return ;
        }
        if(!ValidationUtils.isValidAge(age))
        {
            System.out.println("Age not applicable");
            return ;
        }
        User finduser=inMemoryUserRepository.findEmailId(emailId);
        System.out.println(finduser);
        if(finduser!=null)
        {

            System.out.println("Enter a Different Email ID");
            return ;
        }
        User user = new User(
                name,
                age,
                password,
                emailId,
                gender

        );
        inMemoryUserRepository.saveUser(user);
    }
    public User signin(String emailId,String password)

    {
        if(!ValidationUtils.isValidEmail(emailId))
        {
            System.out.println(emailId);
            System.out.println("Wrong EmailID");
            return null;
        }
        if(!ValidationUtils.isValidPassword(password))
        {
            System.out.println("Enter password more than 8 characters");
            return null;
        }

       User finduser=inMemoryUserRepository.findEmailId(emailId);

       if(finduser==null)
       {
           System.out.println("Account do Not Exist");
           return null;
       }
       if(!Objects.equals(finduser.getPassword(), password))
       {
           System.out.println("Wrong password");
           return null;
       }

        System.out.println("Successfully Signed");
       return finduser;
    }
    public void addPassenger(
            User user,
            String name,
            int age,
            Gender gender)
    {
        Passenger passengers =
                new Passenger(
                        name,
                        age,
                        gender
                );

        user.getPassengers()
                .add(passengers);
    }



}