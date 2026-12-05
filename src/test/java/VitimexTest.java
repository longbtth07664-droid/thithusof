import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class VitimexTest {
    @Test
  public void Test() throws InterruptedException{

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://www.vietjetair.com/");
        Thread.sleep(20000);
        driver.findElement(By.xpath("//button[@data-home-search-dock-silent=\"true\"]")).click();
        driver.findElement(By.xpath("//p[text()='Điểm khởi hành']")).click();
        driver.findElement(By.xpath("//span[text()='Hà Nội']")).click();
        driver.findElement(By.xpath("//input[@placeholder=\"Điểm đến\"]")).click();
        driver.findElement(By.xpath("//span[text()='Tp. Hồ Chí Minh']")).click();
    }
}
