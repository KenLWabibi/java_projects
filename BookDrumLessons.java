import java.util.Scanner;//for reading user input

/* 
   The purpose of this program is to silmulate a drum lesson booking
   system with different membership types.
   
   The program will perform the following tasks:
   
   1. Display Welcome Message
   2. Get Membership Type
   3. Determine Membership Perks
   4. Display Membership Info
   5. Booking Drum Lessons (Loop)
   6. Display Final Invoice  
*/

public class BookDrumLessons
{
   // Shared Scanner Instance
   static Scanner scanner = new Scanner(System.in);
   
   //Main Method
    public static void main(String[] args) 
    {        
        System.out.println("Book your Drum Lesson Today!");
   
        
        String membershipType = getMembershipType();
   
        //Initialize variables
        double baseCost = getBaseCost(membershipType);
        int freeLessons = getFreeLessons(membershipType);
        double hourlyRate = getHourlyRate(membershipType);
   
        //Call displayMembership() method
        displayMembershipInfo(membershipType, freeLessons, hourlyRate, baseCost);
   
        //Running totals for lesson data
        int totalLessons = 0;
        double totalHours = 0.0;
        double totalCharges = 0.0;
        int remainingFreeLessons = freeLessons;
   
        //Booking loop using validated method
         while (wantsToBookLesson()) 
         {
            double hours = getLessonHours(membershipType, remainingFreeLessons, hourlyRate);
            double cost = calculateLessonCost(remainingFreeLessons, hourlyRate, hours);
   
            if (remainingFreeLessons > 0) {
                remainingFreeLessons--;
            }
   
            totalLessons++;
            totalHours += hours;
            totalCharges += cost;
   
            System.out.printf("Lesson booked for %.2f hours. Cost: $%.2f\n\n", hours, cost);
            System.out.println("Free lessons remaining: " + remainingFreeLessons);
         }
         
         if (totalLessons > 0) {
            //Call displayInvoice() method
            displayInvoice(baseCost, totalLessons, totalHours, totalCharges);
         } else {
            System.out.printf("\nNo drum lessons were booked. \nBase membership cost: $%.2f\n", baseCost);
         }
   
         scanner.close();     
    }
    
    //Method that presents the user with the choices to enter their membership type
    public static String getMembershipType() 
    {
        String input;

        while (true) 
        {
            System.out.print("\nEnter membership type of Membership: 'Emerald' or 'Ruby': ");
            input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("Emerald") || input.equalsIgnoreCase("Ruby")) {
                return input.substring(0, 1).toUpperCase() + input.substring(1).toLowerCase();
            } else {
                System.out.println("\nERROR: Invalid membership entered. Try Again.");
            }
        }
    }

    //Method that accepts the membership type and return base cost 
    public static double getBaseCost(String membershipType) 
    {
        if (membershipType.equals("Emerald")) 
            return 60.25;
        else 
            return 77.95;
    }
    
    /*Method that accepts the membership type and return the maximum free drum lessons 
      that are included in the membership*/
    public static int getFreeLessons(String membershipType) 
    {
        if (membershipType.equals("Emerald")) 
            return 1;
        else 
            return 3;
    }
    
    //Method that accepts the membership type and return the hourly rate for drum lessons
    public static double getHourlyRate(String membershipType) 
    {
        if (membershipType.equals("Emerald")) return 18.95;
        else return 16.75;
    }
    
    /*Method accepts the input of the number of hours a user desires to book for a drum lesson 
      validate lesson hours*/
    public static double getLessonHours(String membershipType, int remainingFreeLessons, double hourlyRate) 
    {
        double hours = 0.0;
                
        System.out.print("\nHow many hours are you looking to book for this drum lesson? (min:1 hour - max: 3.5 hours): ");

        while (true) {
            if (scanner.hasNextDouble()) 
            {
                hours = scanner.nextDouble();
                scanner.nextLine(); //clear buffer 

                if (hours >= 1.0 && hours <= 3.5) 
                {
                    return hours;
                } 
                else 
                {
                    System.out.print("ERROR: You must enter between 1 and 3.5 hours. Try again. ");
                }
            } 
            else 
            {
                scanner.nextLine(); //clear buffer
                System.out.print("ERROR: You must enter between 1 and 3.5 hours. Try again. ");
            }
        }
    }
    
    //Booking loop input validator (yes/y or no/n)
    public static boolean wantsToBookLesson() 
    {
        String response;

        while (true) {
            System.out.print("\nEnter y or yes to book a drum lesson. Enter no or n to stop and process your invoice: ");
            response = scanner.nextLine().trim().toLowerCase();

            if (response.equals("yes") || response.equals("y")) {
                return true;
            } else if (response.equals("no") || response.equals("n")) {
                return false;
            } else {
                System.out.println("ERROR: Invalid response. Try again.");
            }
        }
    }

    //Method that calculates the price of a single drum lesson
    public static double calculateLessonCost(int remainingFreeLessons, double hourlyRate, double hoursBooked) 
    {
        if (remainingFreeLessons > 0) 
        {
            return 0.0;
        } 
        else 
        {
            return hourlyRate * hoursBooked;
        }
    }
    
    //Method to display information about the customer's membership
    public static void displayMembershipInfo(String membershipType, int freeLessons, double hourlyRate, double baseCost) 
    {
        System.out.println("--------------------------------------------------");
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Free Drum Lessons Included: " + freeLessons);
        System.out.printf("Hourly Rate for Drum Lessions: $%.2f per session\n", hourlyRate);
        System.out.println("--------------------------------------------------");
        System.out.printf(membershipType + " Base Cost: $%.2f\n", baseCost);
        System.out.println("--------------------------------------------------");
    }

    /*Method that displays a final invoice for a customer's membership 
      along with included drum lesson fees.*/
    public static void displayInvoice(double baseCost, int totalLessons, double totalHours, double totalCharges) 
    {
        System.out.println("\n\t*******Invoice*******");
        System.out.printf("Membership Base Cost: $%.2f\n", baseCost);
        System.out.println("Number of Drum Lessons: " + totalLessons);
        System.out.printf("Total Hours of Drum Lessons: %.2f\n", totalHours);
        System.out.println("---------------------------------------");
        System.out.printf("Drum Lesson Charges: $%.2f\n", totalCharges);
        System.out.printf("\nTotal Charges: $%.2f\n", baseCost + totalCharges);
    }
       
}   