package framesAndWindows;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramesCheck {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/nested_frames");
		
		//switch to Top frame 
		WebElement topFrame = driver.findElement(By.xpath("//frame[@src='/frame_top']")); 
		driver.switchTo().frame(topFrame);
		System.out.println("I am inside top frame ");
		
		//No. of frames inside Top frame 
		List<WebElement> frames = driver.findElements(By.tagName("frame"));
		System.out.println("List of frames inside Top Frame " + frames);
		System.out.println("No. of frames inside Top Frame " + frames.size());
		
		//Left Frame 
		WebElement leftFrame = driver.findElement(By.xpath("//frame[@src='/frame_left']")); 
		driver.switchTo().frame(leftFrame);
		System.out.println("I am inside left frame ");
		WebElement leftFrameText = driver.findElement(By.tagName("Body"));
		System.out.println("Text inside leftFrame : " +leftFrameText.getText() );
		driver.switchTo().defaultContent();
		driver.switchTo().frame(topFrame);
		System.out.println("I am inside topframe");
		
		//Middle Frame 
		WebElement middleFrame = driver.findElement(By.xpath("//frame[@src='/frame_middle']")); 
		driver.switchTo().frame(middleFrame);
		System.out.println("I am inside middle frame ");
		WebElement middleFrameText = driver.findElement(By.tagName("Body"));
		System.out.println("Text inside middleFrame : " +middleFrameText.getText() );
		driver.switchTo().defaultContent();
		driver.switchTo().frame(topFrame);
		System.out.println("I am inside topframe");
		
		//Right Frame 
		WebElement rightFrame = driver.findElement(By.xpath("//frame[@src='/frame_right']")); 
		driver.switchTo().frame(rightFrame);
		System.out.println("I am inside right frame ");
		WebElement rightFrameText = driver.findElement(By.tagName("body"));
		System.out.println("Text inside right Frame : " +rightFrameText.getText() );
		driver.switchTo().defaultContent();
		
		//Bottom Frame
		WebElement bottomFrame = driver.findElement(By.xpath("//frame[@src='/frame_bottom']")); 
		driver.switchTo().frame(bottomFrame);
		System.out.println("I am inside bottom frame ");
		WebElement bottomFrameText = driver.findElement(By.tagName("body"));
		System.out.println("Text inside Bottom Frame : " +bottomFrameText.getText() );
		driver.switchTo().defaultContent();
		System.out.println("I am out of frames");
	
		//pagetitle verification 
		String title = driver.getTitle();
		if(title.equals("FRAMES"))
		{
			System.out.println("Title is Frames");
			
		}
		else 
		{
			System.out.println("Title is not Frames");
		}
		
		Thread.sleep(5000);
		driver.quit();
		

	}

}
