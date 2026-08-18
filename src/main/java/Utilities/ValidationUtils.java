package Utilities;

public class ValidationUtils {

    public static boolean isValidEmail(String email)
    {
        return email.contains("@")
                && email.contains(".");
    }
    public static boolean isValidPassword(String password)
    {
        if(password == null)
        {
            return false;
        }

        return password.length() >= 8;
    }
    public static boolean isValidAge(int age)
    {
        return age >= 0 && age <= 120;
    }
    public static boolean isValidName(String name)
    {
        return name.matches("[a-zA-Z ]+");
    }
}