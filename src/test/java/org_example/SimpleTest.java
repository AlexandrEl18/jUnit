package org_example;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class SimpleTest {
    @BeforeEach
    void setup(){
        Selenide.open("https://ya.ru");
    }
    @ValueSource(strings ={"Selenide","Allure"} )
    @ParameterizedTest(name = "В поисковой выдаче яндекса должно отображаться 10 результатов по запросу{0} ")

    void searchResultsShouldBeGreaterThan10(String testData){
        $("#text").setValue(testData);
        $("button[type='submit']").click();
        $$("li.serp-item").shouldHave(sizeGreaterThanOrEqual(10));

    }
}
