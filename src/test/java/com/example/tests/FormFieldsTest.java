package com.example.tests;

import io.qameta.allure.*;
import com.example.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Practice Automation")
@Feature("Работа с полями и формами")
public class FormFieldsTest extends BaseTest {

    @Test(description = "Позитивный тест: успешная отправка формы")
    @Story("Пользователь корректно заполняет форму")
    @Severity(SeverityLevel.CRITICAL)
    public void shouldSubmitFormSuccessfully() {
        mainFormPage
                .inputName("Stepan")
                .inputPassword("12345")
                .selectDrink("Milk")
                .selectDrink("Coffee")
                .selectColor("Yellow")
                .selectRandomAutomationOption()
                .inputEmail("name@example.com")
                .fillMessageWithCalculatedText()
                .clickSubmit();

        String actualAlertText = mainFormPage.getAlertText();

        Assert.assertEquals(
                actualAlertText,
                "Message received!",
                "После успешной отправки формы должен отображаться alert с текстом 'Message received!'"
        );

        mainFormPage.acceptAlert();
    }

    @Test(description = "Негативный тест: форма не отправляется без обязательного поля Name")
    @Story("Пользователь не заполняет обязательное поле Name")
    @Severity(SeverityLevel.NORMAL)
    public void shouldShowValidationForEmptyRequiredName() {
        mainFormPage
                .inputPassword("12345")
                .selectDrink("Milk")
                .selectDrink("Coffee")
                .selectColor("Yellow")
                .selectRandomAutomationOption()
                .inputEmail("name@example.com")
                .fillMessageWithCalculatedText()
                .clickSubmit();

        String validationMessage = mainFormPage.getNameValidationMessage();

        Assert.assertFalse(
                validationMessage == null || validationMessage.isBlank(),
                "Для пустого обязательного поля Name браузер должен показать сообщение валидации"
        );
    }
}