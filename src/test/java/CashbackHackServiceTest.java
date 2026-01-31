import org.junit.Test;
import org.junit.Assert;
import ru.netology.service.CashbackHackService;


public class CashbackHackServiceTest {

    @Test

    public void shouldCalculateServiceOne(){
        CashbackHackService service = new CashbackHackService();

        int amount = 500;
        int actual = service.remain(amount);
        int expected = 500;

        Assert.assertEquals(expected, actual);
    }

    @Test

    public void shouldCalculateServiceTwo(){
        CashbackHackService service = new CashbackHackService();

        int amount = 1000;
        int actual = service.remain(amount);
        int expected = 0;

        Assert.assertEquals(expected, actual);
    }

    @Test

    public void shouldCalculateServiceThree(){
        CashbackHackService service = new CashbackHackService();

        int amount = 1500;
        int actual = service.remain(amount);
        int expected = 500;

        Assert.assertEquals(expected, actual);
    }




}
