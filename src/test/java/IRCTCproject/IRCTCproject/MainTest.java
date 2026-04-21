package IRCTCproject.IRCTCproject;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class MainTest extends BaseTest {

    @Test
    public void testSearchTrains() throws IOException, InterruptedException {

        Properties props = new Properties();
        FileInputStream fis = new FileInputStream(
                System.getProperty("user.dir") + "\\src\\test\\resources\\Config\\config.properties");
        props.load(fis);

        String from = props.getProperty("from");
        String to = props.getProperty("to");

        SearchPage search = new SearchPage(driver);

        search.enterFromStation(from);
        search.enterToStation(to);
        search.searchTrains();
        search.printAvailableTrains();
        search.takeScreenShot();
    }
}