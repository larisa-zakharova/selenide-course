package github;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;


public class SelenideRepositorySearch {

    @BeforeAll
    static void initialConfig() {
        Configuration.browserSize = "1920x1080";
        Configuration.pageLoadStrategy = "eager";
    }

    @Test
    void shouldFindSelenideRepositoryAtTheTop() {

        // 1. открыть главную страницу
        open("https://github.com");
        // ввести в поле поиска selenide  нажать Enter
        $("[placeholder='Search or jump to...']").click();
        $("#query-builder-test").setValue("selenide").pressEnter();

        // 2. кликнуть на первый репозиторий ищ списка найденных

        //$() всегда возвращает первый подходящий элемент, поэтому код уже кликает по первому элементу
        //$("a.prc-Link-Link-85e08[href='/selenide/selenide']").click();
        //Явное указание первого элемента (избыточно, но понятно)
        $$("a.prc-Link-Link-85e08[href='/selenide/selenide']").first().click();

        // 3. проверка: заголовок selenide/selenide
        $("#repository-container-header").shouldHave(text("selenide / selenide"));

        //sleep(5000);

    }
}

