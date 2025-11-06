package pgms;

//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Pgm01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.setProperty("webdriver.chrome.driver", "C:\\automation\\eclipse\\Chromedriver\\chromedriver.exe");
	    EdgeDriver d=new EdgeDriver();
		//ChromeDriver d=new ChromeDriver();
	    d.get("https://www.google.com");
	    
	}

}
