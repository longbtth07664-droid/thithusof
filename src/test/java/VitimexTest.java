import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VitimexTest {
    @Test
  public void Test() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.vietjetair.com/");
        Thread.sleep(20000);
        driver.findElement(By.xpath("//button[@data-home-search-dock-silent=\"true\"]")).click();
        driver.findElement(By.xpath("//p[text()='Điểm khởi hành']")).click();
        driver.findElement(By.xpath("//span[text()='Hà Nội']")).click();
        driver.findElement(By.xpath("//input[@placeholder=\"Điểm đến\"]")).click();
        driver.findElement(By.xpath("//span[text()='Tp. Hồ Chí Minh']")).click();
        Thread.sleep(20000);
        driver.findElement(By.xpath("//p[text()='DD/MM/YYYY']")).click();
        driver.findElement(By.xpath("//span[text()='010']")).click();
        driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/div[3]/div[2]/div/div[2]/div[3]/div[3]/button")).click();
    }
}
