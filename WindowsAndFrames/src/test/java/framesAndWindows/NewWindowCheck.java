package framesAndWindows;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindowCheck {

	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver(); 
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/windows");
		
		 driver.findElement(By.xpath("//a[@href='/windows/new']")).click();
		
		 Set<String> windowHandleIds = driver.getWindowHandles();
		 System.out.println(windowHandleIds);
		 System.out.println(windowHandleIds.size());
		 
		Iterator<String> iteratorname =  windowHandleIds.iterator();
		String parentwindow = iteratorname.next();
		String childwindow = iteratorname.next();
		driver.switchTo().window(childwindow); 
		
		System.out.println("New Window is present");	
		System.out.println(driver.getTitle());
		Thread.sleep(5000);
		driver.close();
		driver.switchTo().window(parentwindow);
		System.out.println("Parent window is active");
		Thread.sleep(5000);
		driver.quit();
		

	}

}
