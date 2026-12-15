import java.util.Scanner;

public class EventDemo
{
    public static final int MIN_GUESTS = 5;
    public static final int MAX_GUESTS = 100;

    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        Event event1 = new Event("A101", 0);
        Event event2 = new Event("B202", 0);
        Event event3 = new Event("C303", 0);

        event1.setGuests(promptForGuests(input, event1));
        event2.setGuests(promptForGuests(input, event2));
        event3.setGuests(promptForGuests(input, event3));

        System.out.println();
        displayEvent(event1);
        displayEvent(event2);
        displayEvent(event3);

        Event smallest = event1;
        if (event2.getGuests() < smallest.getGuests())
        {
            smallest = event2;
        }
        if (event3.getGuests() < smallest.getGuests())
        {
            smallest = event3;
        }

        System.out.println();
        System.out.println("Event with the fewest guests: " + smallest.getEventNumber());
        for (int i = 0; i < smallest.getGuests(); i++)
        {
            System.out.println("Please come to my event!");
        }

        input.close();
    }

    public static int promptForGuests(Scanner input, Event event)
    {
        int guests = 0;
        boolean valid = false;
        while (!valid)
        {
            System.out.print("Enter number of guests for event " + event.getEventNumber()
                + " (" + MIN_GUESTS + "-" + MAX_GUESTS + "): ");
            if (input.hasNextInt())
            {
                guests = input.nextInt();
                if (guests >= MIN_GUESTS && guests <= MAX_GUESTS)
                {
                    valid = true;
                }
                else
                {
                    System.out.println("Number of guests must be between "
                        + MIN_GUESTS + " and " + MAX_GUESTS + " inclusive.");
                }
            }
            else
            {
                System.out.println("Please enter a whole number.");
                input.next();
            }
        }
        return guests;
    }

    public static void displayEvent(Event event)
    {
        System.out.println("Event number: " + event.getEventNumber());
        System.out.println("Guests: " + event.getGuests());
        System.out.println("Price per guest: $" + event.getPricePerGuest());
        System.out.println("Total price: $" + event.getPrice());
        System.out.println("Large event: " + event.isLargeEvent());
        System.out.println();
    }
}