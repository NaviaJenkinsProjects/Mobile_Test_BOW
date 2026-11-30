package com.demo;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.baseclass.BaseClass;

public class Value extends BaseClass {
	
	public static void main(String[] args) throws IOException {
		
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

// Take screenshot
File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

// Save location
String path = "D:\\Project\\Mobile_Test\\Images\\OI_" + timestamp + ".png";
File dest = new File(path);

// Ensure folder exists
dest.getParentFile().mkdirs();

// Copy screenshot
FileUtils.copyFile(src, dest);

System.out.println("Screenshot saved: " + dest.getAbsolutePath());

	}

}
