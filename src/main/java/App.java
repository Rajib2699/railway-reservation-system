import Entities.*;
import Enums.Gender;
import Enums.SeatType;
import RepositoryImplement.InMemoryTrainRepository;
import Services.BookingServices;
import Services.TrainServices;
import Services.UserServices;

import java.util.List;
import java.util.Scanner;

class App
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        UserServices userService = new UserServices();

        User currentUser = null;
        TrainServices trainServices=new TrainServices();
        BookingServices bookingServices=new BookingServices(trainServices);




        while(true)
        {
            System.out.println("\n====================");
            System.out.println("1. Signup");
            System.out.println("2. Signin");
            System.out.println("3. Logout");
            System.out.println("4. Exit");
            System.out.println("5. Find Train");
            System.out.println("6. Add Passengers");
            System.out.println("7. View Seats");
            System.out.println("8. Booking Service");

            System.out.println("====================");

            int choice;

            try
            {
                choice = scanner.nextInt();
                scanner.nextLine();
            }
            catch(Exception e)
            {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                scanner.nextLine();
                continue;
            }

            switch(choice)
            {
                case 1:

                    System.out.println("Enter your Name");
                    String name = scanner.nextLine();

                    int age;

                    try
                    {
                        System.out.println("Enter your age");
                        age = scanner.nextInt();
                        scanner.nextLine();
                    }
                    catch(Exception e)
                    {
                        System.out.println("Invalid age. Please enter a valid number.");
                        scanner.nextLine();
                        continue;
                    }

                    System.out.println("Enter Email:");
                    String email = scanner.nextLine();

                    System.out.println("Enter Password:");
                    String password = scanner.nextLine();

                    System.out.println("Select Gender:");
                    System.out.println("M -> Male");
                    System.out.println("F -> Female");
                    System.out.println("O -> Other");

                    String genderInput = scanner.nextLine();

                    Gender gender;

                    switch(genderInput.toUpperCase())
                    {
                        case "M":
                            gender = Gender.MALE;
                            break;

                        case "F":
                            gender = Gender.FEMALE;
                            break;

                        case "O":
                            gender = Gender.OTHER;
                            break;

                        default:
                            System.out.println("Invalid Gender Selection.");
                            continue;
                    }

                    userService.signup(
                            name,
                            age,
                            email,
                            password,
                            gender
                    );

                    break;

                case 2:

                    System.out.println("Enter Email:");
                    email = scanner.nextLine();

                    System.out.println("Enter Password:");
                    password = scanner.nextLine();

                    currentUser =
                            userService.signin(email, password);

                    break;

                case 3:

                    if(currentUser == null)
                    {
                        System.out.println("No User Logged In.");
                    }
                    else
                    {
                        currentUser = null;
                        System.out.println("Logged Out Successfully.");
                    }

                    break;

                case 4:

                    System.out.println("Thank You For Using Ticket Booking System.");
                    return;

                case 5:
                    System.out.println("Enter your source station");
                    String source= scanner.nextLine();
                    System.out.println("Enter your destination station");
                    String Destination= scanner.nextLine();
                 List<Train>trains= trainServices.returnTrains(source,Destination);
                 if(trains.isEmpty())
                 {
                     System.out.println("No Trains running through this route");
                 }
                 else
                 System.out.println(trains);
                 break;

                case 6:
                    if(currentUser==null)
                    {
                        System.out.println("Login First");
                        break;
                    }
                    System.out.println(
                            "How many passengers do you want to add?"
                    );

                    int passengerCount;

                    try
                    {
                        passengerCount = scanner.nextInt();
                        scanner.nextLine();
                    }
                    catch(Exception e)
                    {
                        System.out.println(
                                "Invalid Number"
                        );

                        scanner.nextLine();
                        break;
                    }

                    for(int i = 1; i <= passengerCount; i++)
                    {
                        System.out.println(
                                "\nPassenger " + i
                        );

                        System.out.println(
                                "Enter Passenger Name"
                        );

                        String passengerName =
                                scanner.nextLine();

                        System.out.println(
                                "Enter Passenger Age"
                        );

                        int passengerAge;

                        try
                        {
                            passengerAge =
                                    scanner.nextInt();

                            scanner.nextLine();
                        }
                        catch(Exception e)
                        {
                            System.out.println(
                                    "Invalid Age"
                            );

                            scanner.nextLine();
                            break;
                        }

                        System.out.println(
                                "Select Gender:"
                        );

                        System.out.println(
                                "M -> Male"
                        );

                        System.out.println(
                                "F -> Female"
                        );

                        System.out.println(
                                "O -> Other"
                        );

                        genderInput = scanner.nextLine();

                        Gender passengerGender;

                        switch(genderInput.toUpperCase())
                        {
                            case "M":
                                passengerGender =
                                        Gender.MALE;
                                break;

                            case "F":
                                passengerGender =
                                        Gender.FEMALE;
                                break;

                            case "O":
                                passengerGender =
                                        Gender.OTHER;
                                break;

                            default:
                                System.out.println(
                                        "Invalid Gender"
                                );
                                continue;
                        }

                        userService.addPassenger(currentUser,passengerName,passengerAge,passengerGender);


                    }

                    System.out.println(
                            "Passengers Added Successfully"
                    );
                    break;

                case 7:
                    System.out.println("Enter Train ID to view seats");
                    String trainId=scanner.nextLine();
                   List<Seat>viewSeats= trainServices.viewSeats(trainId);
                    if(viewSeats.isEmpty())
                    {
                        System.out.println(
                                "Train not found or no seats available."
                        );
                    }
                    else
                    {
                        System.out.println(viewSeats);
                    }
                    break;

                case 8:
                    System.out.println("Book Ticket");
                    if(currentUser==null)
                    {
                        System.out.println("User not found");
                        break;
                    }
                    if(currentUser.getPassengers().isEmpty())
                    {
                        System.out.println("Passengers not added .Please add passengers to book ticket");
                         break;
                    }
                    System.out.println("Enter your source station");
                     source= scanner.nextLine();
                    System.out.println("Enter your destination station");
                    Destination= scanner.nextLine();
                    trains= trainServices.returnTrains(source,Destination);
                    if(trains.isEmpty())
                    {
                        System.out.println("No Trains running through this route");
                        break;
                    }
                    else
                        System.out.println(trains);
                    System.out.println("Enter the Train ID");
                     trainId=scanner.nextLine();
                    viewSeats= trainServices.viewSeats(trainId);
                    if(viewSeats.isEmpty())
                    {
                        System.out.println(
                                "Train not found or no seats available."
                        );
                        break;
                    }
                    else
                    {
                        System.out.println(viewSeats);
                    }

                    System.out.println("Choose Seat Type");
                    System.out.println("1. Sleeper");
                    System.out.println("2. AC 3 Tier");
                    System.out.println("3. AC 2 Tier");
                    System.out.println("4. General");

                    int seatChoice = scanner.nextInt();
                    scanner.nextLine();

                    SeatType selectedSeatType=null;

                    switch(seatChoice)
                    {
                        case 1:
                            selectedSeatType = SeatType.SLEEPER;
                            break;

                        case 2:
                            selectedSeatType = SeatType.AC_3_TIER;
                            break;

                        case 3:
                            selectedSeatType = SeatType.AC_2_TIER;
                            break;

                        case 4:
                            selectedSeatType = SeatType.GENERAL;
                            break;

                        default:
                            System.out.println("Invalid Seat Type");
                            break;
                    }
                    if(selectedSeatType==null)
                    {
                        System.out.println("NO seat type selected");
                        break;
                    }
                    Ticket displayTicket=bookingServices.bookTicket(currentUser,trainId,selectedSeatType);

                     System.out.println("-----Your Ticket ----");
                     System.out.println(displayTicket);









                default:

                    System.out.println("Please select a valid option between 1 and 6.");
            }
        }
    }
}