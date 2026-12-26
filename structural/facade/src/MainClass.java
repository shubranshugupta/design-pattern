import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import facade.ECommerceFacade;

public class MainClass {
    public static void main(String[] args) throws Exception {
        // Work on a copy, so that buying a product does not modify the sample data
        Files.copy(Paths.get("data.csv"), Paths.get("inventory.csv"), StandardCopyOption.REPLACE_EXISTING);

        ECommerceFacade eCommerceFacade = new ECommerceFacade("inventory.csv");
        eCommerceFacade.buyProduct(1, 2, "123 Main St", "1234567890");
    }
}
