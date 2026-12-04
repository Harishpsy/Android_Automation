package components;

import io.appium.java_client.android.AndroidDriver;
import pages.BasePage;

/**
 * Reusable UI widget for the three-dots bottom sheet (Share, Save/Remove, Report, Cancel).
 */
public class ThreeDotsSheet extends BasePage {

    public ThreeDotsSheet(AndroidDriver driver) {
        super(driver);
    }

    public ThreeDotsSheet open() throws InterruptedException {
        threedots();
        return this;
    }

    public ThreeDotsSheet shareItem() throws InterruptedException {
        share();
        return this;
    }

    public ThreeDotsSheet reportItem() throws InterruptedException {
        reportAction();
        return this;
    }

    public ThreeDotsSheet toggleSave() {
        removedSaved();
        return this;
    }

    public ThreeDotsSheet dismiss() {
        cancel();
        return this;
    }
}
