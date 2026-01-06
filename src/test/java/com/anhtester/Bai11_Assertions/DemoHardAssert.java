package com.anhtester.Bai11_Assertions;

import com.anhtester.common.BaseTest;
import com.anhtester.common.LocatorsCRM;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DemoHardAssert extends BaseTest {

    @Test
    public void testLoginSuccess() {
        driver.get("https://crm.anhtester.com/admin/authentication");

        // Kiểm tra đối tượng header và giá trị header
        Assert.assertTrue(driver.findElement(By.xpath(LocatorsCRM.headerLogin)).isDisplayed(), "Header login page not display.");
        Assert.assertEquals(driver.findElement(By.xpath(LocatorsCRM.headerLogin)).getText(), "Login", "Giá trị header không đúng.");

        // Điền thông tin đăng nhập
        driver.findElement(By.xpath(LocatorsCRM.inputEmail)).sendKeys("admin@example.com");
        driver.findElement(By.xpath(LocatorsCRM.inputPassword)).sendKeys("123456");

        // Nhấn nút Login
        driver.findElement(By.xpath(LocatorsCRM.buttonLogin)).click();

        // Kiểm tra đã đăng nhập thành công (Menu Dashboard hiển thị)
        // Lưu ý để sử dùng asser thì hàm findElements bắt buộc phải tìm thấy được e và nếu không sẽ hiển thị ngay lỗi chô tìm ko cần đến bước assert
        Assert.assertTrue(driver.findElement(By.xpath(LocatorsCRM.menuDashboard)).isDisplayed(), "Menu Dashboard not display.");
        Assert.assertEquals(driver.findElement(By.xpath(LocatorsCRM.menuDashboard)).getText(), "Dashboard123", "Giá trị menu dashboard không đúng.");

    }

}
