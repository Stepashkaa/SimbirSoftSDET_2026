package com.example.pages;

import io.qameta.allure.Step;
import com.example.utils.WaitUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class MainFormPage {

    private final WebDriver driver;

    public MainFormPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "name-input")
    private WebElement nameField;

    @FindBy(css = "input[type='password']")
    private WebElement passwordField;

    @FindBy(id = "automation")
    private WebElement automationSelect;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "message")
    private WebElement messageField;

    @FindBy(id = "submit-btn")
    private WebElement submitButton;

    @FindBy(xpath = "//legend[contains(.,'Automation tools')]/following-sibling::ul[1]/li")
    private List<WebElement> automationTools;

    @FindBy(xpath = "//input[@name='fav_drink']")
    private List<WebElement> drinkCheckboxes;

    @FindBy(xpath = "//input[@name='fav_color']")
    private List<WebElement> colorRadioButtons;

    @Step("Ввести Name = {name}")
    public MainFormPage inputName(String name) {
        WebElement element = WaitUtils.waitForVisibility(driver, nameField);
        element.clear();
        element.sendKeys(name);
        return this;
    }

    @Step("Ввести Password")
    public MainFormPage inputPassword(String password) {
        WebElement element = WaitUtils.waitForVisibility(driver, passwordField);
        element.clear();
        element.sendKeys(password);
        return this;
    }

    @Step("Выбрать напиток: {drinkName}")
    public MainFormPage selectDrink(String drinkName) {
        WebElement target = drinkCheckboxes.stream()
                .filter(el -> drinkName.equalsIgnoreCase(el.getAttribute("value")))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Напиток не найден: " + drinkName));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                target
        );

        WebElement clickable = WaitUtils.waitForClickability(driver, target);

        if (!clickable.isSelected()) {
            try {
                clickable.click();
            } catch (ElementClickInterceptedException e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", clickable);
            }
        }

        return this;
    }

    @Step("Выбрать цвет: {colorName}")
    public MainFormPage selectColor(String colorName) {
        WebElement target = colorRadioButtons.stream()
                .filter(el -> colorName.equalsIgnoreCase(el.getAttribute("value")))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Цвет не найден: " + colorName));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                target
        );

        WebElement clickable = WaitUtils.waitForClickability(driver, target);

        try {
            clickable.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", clickable);
        }

        return this;
    }

    @Step("Выбрать случайный вариант в 'Do you like automation?'")
    public MainFormPage selectRandomAutomationOption() {
        Select select = new Select(WaitUtils.waitForVisibility(driver, automationSelect));
        List<WebElement> options = select.getOptions();

        if (options.isEmpty()) {
            throw new IllegalStateException("Список automation пуст");
        }

        int randomIndex = new Random().nextInt(options.size());
        select.selectByIndex(randomIndex);
        return this;
    }

    @Step("Ввести Email = {email}")
    public MainFormPage inputEmail(String email) {
        WebElement element = WaitUtils.waitForVisibility(driver, emailField);
        element.clear();
        element.sendKeys(email);
        return this;
    }

    @Step("Заполнить Message автоматически")
    public MainFormPage fillMessageWithCalculatedText() {
        int toolsCount = automationTools.size();

        String longestTool = automationTools.stream()
                .map(WebElement::getText)
                .max(Comparator.comparingInt(String::length))
                .orElse("Не найдено");

        String text = String.format(
                "Количество инструментов: %d. Инструмент с наибольшим количеством символов: %s",
                toolsCount,
                longestTool
        );

        WebElement element = WaitUtils.waitForVisibility(driver, messageField);
        element.clear();
        element.sendKeys(text);
        return this;
    }

    @Step("Нажать Submit")
    public MainFormPage clickSubmit() {
        WebElement button = WaitUtils.waitForClickability(driver, submitButton);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});",
                button
        );

        try {
            button.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
        }

        return this;
    }

    @Step("Получить текст alert")
    public String getAlertText() {
        return WaitUtils.waitForAlert(driver).getText();
    }

    @Step("Подтвердить alert")
    public MainFormPage acceptAlert() {
        WaitUtils.waitForAlert(driver).accept();
        return this;
    }

    @Step("Проверить browser validation message у Name")
    public String getNameValidationMessage() {
        return nameField.getAttribute("validationMessage");
    }
}