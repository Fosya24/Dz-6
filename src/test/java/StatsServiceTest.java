import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.netology.stats.StatsService;

public class StatsServiceTest {

    private final StatsService service = new StatsService();

    @Test
    public void sumSalesTest() {
        long[] arr = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int actual = service.sumSales(arr);
        int expected = 180;
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void averageSalesTest() {
        long[] arr = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int actual = service.averageSales(arr);
        int expected = 15;
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void peakSalesNumberMonthTest() {
        long[] arr = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int actual = service.peakSalesNumberMonth(arr);
        int expected = 6;
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void minSalesTest() {
        long[] arr = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int actual = service.minSales(arr);
        int expected = 9;
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void monthLowSalesTest() {
        long[] arr = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int actual = service.monthLowSales(arr);
        int expected = 5;
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void monthHighSalesTest() {
        long[] arr = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        int actual = service.monthHighSales(arr);
        int expected = 5;
        Assertions.assertEquals(expected, actual);
    }
}