public class Event
{
    public final static int LOW_PRICE_PER_GUEST = 32;
    public final static int HIGH_PRICE_PER_GUEST = 35;
    public final static int LARGE_EVENT = 50;

    private String eventNumber;
    private int guests;
    private int pricePerGuest;
    private int price;

    public Event()
    {
        this("A000", 0);
    }
    public Event(String eventNumber, int guests)
    {
        setEventNumber(eventNumber);
        setGuests(guests);
    }
    public void setEventNumber(String eventNumber)
    {
        this.eventNumber = eventNumber;
    }
    public void setGuests(int guests)
    {
        this.guests = guests;
        if (isLargeEvent())
        {
            pricePerGuest = LOW_PRICE_PER_GUEST;
        }
        else
        {
            pricePerGuest = HIGH_PRICE_PER_GUEST;
        }
        price = guests * pricePerGuest;
    }
    public String getEventNumber()
    {
        return eventNumber;
    }
    public int getGuests()
    {
        return guests;
    }
    public int getPricePerGuest()
    {
        return pricePerGuest;
    }
    public int getPrice()
    {
        return price;
    }
    public boolean isLargeEvent()
    {
        return guests >= LARGE_EVENT;
    }
}