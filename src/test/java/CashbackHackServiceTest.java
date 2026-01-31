import org.testng.annotations.Test;
import org.testng.Assert;
import ru.netology.service.CashbackHackService;


public class CashbackHackServiceTest {

    @Test

    void shouldCalculateServiceOne(){
        CashbackHackService service = new CashbackHackService();

        int amount = 500;
        int actual = service.remain(amount);
        int expected = 500;

        Assert.assertEquals(actual, expected);
    }

    @Test

    void shouldCalculateServiceTwo(){
        CashbackHackService service = new CashbackHackService();

        int amount = 1000;
        int actual = service.remain(amount);
        int expected = 0;

        Assert.assertEquals(actual, expected);
    }

    @Test

    void shouldCalculateServiceThree(){
        CashbackHackService service = new CashbackHackService();

        int amount = 1500;
        int actual = service.remain(amount);
        int expected = 500;

        Assert.assertEquals(actual, expected);
    }




}
