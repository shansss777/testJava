import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestSelenide {
    @Test
    void userCanSearchKeyword() {
        // Настройка браузера (по желанию)
        Configuration.browser = "chrome";

        // Открыть сайт
        open("https://google.com");
        // Ввести запрос и нажать Enter
        $(byName("q")).setValue("Selenide, how to use?").pressEnter();
        sleep(1000);
        // Проверить результат
        $("#search").shouldHave(text("Selenide"));
    }

    @Test
    void simpleTrainingTest() {
        var leftHandle = $("#left_slider_c4ca4238a0b923820dcc509a6f75849b");
        var elem = $$(".smart-filter-parameters-box-title-text").filterBy(text("Производитель"));
        var royalCanin = $("label.smart-filter-checkbox-text.form-check-label[data-role='label_arrFilter_134_1755155148'][for='arrFilter_134_1755155148']");
        var clickOnFilter = $("#set_filter");


        Configuration.browser = "chrome";

        open("https://www.zookaluga.ru/");

        $(".catalog-section-list-item-link").click();

        String title = $("#pagetitle").getText();
        assertEquals("Товары и корма для кошек", title, "Page is not opening");


        actions()
                .clickAndHold(leftHandle)
                        .moveByOffset(100, 0)
                                .release()
                                        .perform();

        executeJavaScript("window.scrollBy(0, window.innerHeight / 2);");

        elem.first().click();
        System.out.println("Выбран производитель");

        sleep(1000*2);

        royalCanin.click();

        executeJavaScript("window.scrollBy(0, window.innerHeight / 2);");
//        actions().moveToElement($("#set_filter")).perform();
        clickOnFilter.click();

        sleep(1000*3);
    }
}