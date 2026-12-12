import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AviaSoulsTest {

    @Test
    public void shouldCompareTicketsByPrice() {
        Ticket cheap = new Ticket("Москва", "Сочи", 5000, 100, 200);
        Ticket expensive = new Ticket("Москва", "Сочи", 8000, 100, 200);

        assertTrue(cheap.compareTo(expensive) < 0);
        assertTrue(expensive.compareTo(cheap) > 0);
        assertEquals(0, cheap.compareTo(
                new Ticket("Москва", "Сочи", 5000, 300, 400)
        ));
    }

    @Test
    public void searchShouldReturnTicketsSortedByPrice() {
        AviaSouls souls = new AviaSouls();

        souls.add(new Ticket("Москва", "Сочи", 7000, 100, 200));
        souls.add(new Ticket("Москва", "Сочи", 5000, 110, 210));
        souls.add(new Ticket("Москва", "Сочи", 6000, 120, 220));
        souls.add(new Ticket("Москва", "Казань", 4000, 100, 200));

        Ticket[] result = souls.search("Москва", "Сочи");

        assertEquals(3, result.length);
        assertEquals(5000, result[0].getPrice());
        assertEquals(6000, result[1].getPrice());
        assertEquals(7000, result[2].getPrice());
    }

    @Test
    public void timeComparatorShouldCompareByFlightDuration() {
        TicketTimeComparator comparator = new TicketTimeComparator();

        Ticket shortFlight = new Ticket("Москва", "Сочи", 10000, 100, 160);
        Ticket longFlight = new Ticket("Москва", "Сочи", 1000, 100, 220);

        assertTrue(comparator.compare(shortFlight, longFlight) < 0);
        assertTrue(comparator.compare(longFlight, shortFlight) > 0);
        assertEquals(0, comparator.compare(
                shortFlight,
                new Ticket("Москва", "Сочи", 9000, 300, 360)
        ));
    }

    @Test
    public void searchAndSortByShouldSortByFlightDuration() {
        AviaSouls souls = new AviaSouls();

        souls.add(new Ticket("Москва", "Сочи", 7000, 100, 220));
        souls.add(new Ticket("Москва", "Сочи", 5000, 110, 170));
        souls.add(new Ticket("Москва", "Сочи", 6000, 120, 200));

        Ticket[] result = souls.searchAndSortBy(
                "Москва",
                "Сочи",
                new TicketTimeComparator()
        );

        assertEquals(3, result.length);
        assertEquals(5000, result[0].getPrice());
        assertEquals(6000, result[1].getPrice());
        assertEquals(7000, result[2].getPrice());
    }
}