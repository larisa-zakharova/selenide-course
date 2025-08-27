package github;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class BestContributorToSelenide {

    @Test
    void andreiSolntsevShouldBeTheFirstContributor() {
        // 1. открыть страницу репозитория селенида
        open("https://github.com/selenide/selenide");
        // 2. подвести мышку к первому аватару из блока contributors
        $("div.Layout-sidebar").$(byText("Contributors"))
                .closest(".BorderGrid-cell").$$("ul li").first().hover();
        // 3. проверка: во всплывающем окне есть текст Andrei Solntsev
        $(".Popover-message").shouldHave(text(("Andrei Solntsev")));

        //sleep(5000);
    }
}
