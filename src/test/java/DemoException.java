import org.helpclass.BaseClass;
import org.openqa.selenium.By;

public class DemoException extends BaseClass {
	public static void main(String[] args) {
		driver.get("https://checkout.profitroom.com/en/booking/step3/fabric/thecapetonianhotel/WFFMSRY/71a0cc3563deb87fc9794a4a66f2686f?cart_id=c5c035ec-1fcd-4d9e-8bdd-311811d54b05&OfferID=767707&occupancy=3749521@1&rooms=426527&Currency=ZAR&checkin=2026-01-25&checkout=2026-01-26&firstStepOccupancy[r1_adults]=2");
		driver.findElement(By.id("bookerName")).sendKeys("nandhu");
	}
	

}
