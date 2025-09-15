package snap;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
public class AppiumBasics extends BaseTest {
	
	@Test
	public void main() throws MalformedURLException, URISyntaxException, InterruptedException

	{
		Thread.sleep(10000);
		driver.findElement(By.xpath("//android.view.ViewGroup[@content-desc=\"Next, \"]")).click();
		Thread.sleep(3000);
		driver.findElement(AppiumBy.accessibilityId("Next, ")).click();
		Thread.sleep(3000);
		driver.findElement(AppiumBy.accessibilityId("Finish, ")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//android.widget.TextView[@text=\"Log In\"]")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("com.android.permissioncontroller:id/permission_allow_button")).click();
		Thread.sleep(3000);
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"8888888888\")")).sendKeys("9999999999");
		Thread.sleep(3000);
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Get OTP\")")).click();
		Thread.sleep(3000);
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Enter OTP\")")).sendKeys("9999");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//android.view.ViewGroup[@content-desc=\"Log In\"]/android.view.ViewGroup")).click();
		Thread.sleep(20000);
		driver.findElement(AppiumBy.accessibilityId("Pulsar N 150, ")).click();
		Thread.sleep(2000);
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(1)")).click();
		Thread.sleep(2000);
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.ImageView\").instance(4)")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button")).click();
		Thread.sleep(3000);
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.ViewGroup\").instance(30)")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//android.widget.EditText[@text=\"Enter Destination\"]")).sendKeys("Nigdi");
		Thread.sleep(10000);
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().className(\"android.view.ViewGroup\").instance(38)")).click();
		Thread.sleep(10000);
		driver.findElement(AppiumBy.accessibilityId("Start")).click();
		Thread.sleep(20000);
		driver.findElement(AppiumBy.accessibilityId("End Trip")).click();
		Thread.sleep(5000);
		
		
		
		
		
		
		
		
	
	}}
