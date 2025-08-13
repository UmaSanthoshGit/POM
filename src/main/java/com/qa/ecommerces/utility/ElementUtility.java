package com.qa.ecommerces.utility;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ElementUtility {

	private WebDriver driver;

	public ElementUtility(WebDriver driver) {
		this.driver = driver;
	}

	public String getTitle() {
		return driver.getTitle();
	}

	public void doClick(By locator) {
		getElement(locator).click();
	}

	public String doGetText(By locator) {
		return getElement(locator).getText();
	}

	public WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

	public List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

	public void doSendKeys(By locator, String keys) {
		doClear(locator);
		getElement(locator).sendKeys(keys);
	}

	public int getElementCount(By locator) {
		return getElements(locator).size();
	}

	/************** String Type *********************/

	public By getByLocator(String locatorType, String locatorValue) {

		By locator = null;
		switch (locatorType.toLowerCase()) {
		case "id":
			locator = By.id(locatorValue);

		default:
			System.out.println("Please pass the correct locator");
		}
		return locator;

	}

	public WebElement getElement(String locatorType, String locatorValue) {
		return driver.findElement(getByLocator(locatorType, locatorValue));
	}

	public void doSendKeys(String locatorType, String locatorValue, String keys) {
		getElement(locatorType, locatorValue).sendKeys(keys);
	}

	public List<String> getElementsTextList(By locator) {

		List<WebElement> eleList = getElements(locator);
		List<String> actalList = new ArrayList<String>();

		for (WebElement e : eleList) {
			String text = e.getText();
			if (!text.isEmpty()) {
				actalList.add(text);
			}

		}
		return actalList;
	}

	public List<String> getElemetsAttributeList(By locator, String attribute) {
		List<WebElement> eleList = getElements(locator);
		List<String> actualList = new ArrayList<String>();
		for (WebElement e : eleList) {
			String value = e.getAttribute(attribute);
			actualList.add(value);
		}

		return actualList;
	}

	public void printElementList(List<String> eleListName) {
		for (String e : eleListName) {
			System.out.println(e);
		}
	}

	public boolean doIsDispalyed(By locator) {
		return getElement(locator).isDisplayed();

	}

	public boolean isElementExist(By locator) {
		int size = getElements(locator).size();

		if (size >= 1) {
			System.out.println("Element is present in the page" + locator);
			return true;
		} else {
			System.out.println("Element is not present in the page");
			return false;
		}
	}

	/**************************** Select DropDown Methods ******************/

	public void doSelectByIndex(By locator, int value) {
		WebElement text = getElement(locator);
		Select select = new Select(text);
		select.selectByIndex(value);
	}

	public void doSelectByValue(By locator, String value) {
		WebElement text = getElement(locator);
		Select select = new Select(text);
		select.selectByValue(value);
	}

	public void doSelectByVisibleText(By locator, String value) {
		WebElement text = getElement(locator);
		Select select = new Select(text);
		select.selectByVisibleText(value);
	}

	public void selectDropdownUsingGetoptions(By locator, String value) {
		WebElement list = getElement(locator);
		Select select = new Select(list);
		List<WebElement> OptionsList = select.getOptions();
		int size = OptionsList.size();
		System.out.println(size);
		for (WebElement e : OptionsList) {
			String text = e.getText();
			if (text.equals(value)) {
				e.click();
				break;
			}
		}
	}

	public void selectDropdownUsingGetoptionswithIndex(By locator, String value) {
		WebElement list = getElement(locator);
		Select select = new Select(list);
		List<WebElement> OptionsList = select.getOptions();
		System.out.println(OptionsList.size());
		int count = 0;
		for (WebElement e : OptionsList) {
			String text = e.getText();
			System.out.println(count + "::" + text);
			count++;
			if (text.equals(value)) {
				e.click();
				break;
			}
		}
	}

	public void selectDropdownWithoutUsingSelectOption(By locator, String value) {
		List<WebElement> optionDropdown = getElements(locator);
		System.out.println(optionDropdown.size());
		for (WebElement e : optionDropdown) {
			String text = e.getText();
			if (text.equals(value)) {
				e.click();
				break;
			}
		}
	}

	public void doSuggestionListClick(By locator, String value) {
		List<WebElement> suggestionList = getElements(locator);
		System.out.println(suggestionList.size());
		for (WebElement e : suggestionList) {
			String text = e.getText();
			System.out.println(text);
			if (text.contains(value)) {
				e.click();

			}
		}
	}

	/****************** Specific section Links ************/

	public void getElementsLinkonSpecificSection(By locator, String value) {
		List<WebElement> eleLinks = getElements(locator);
		System.out.println(eleLinks.size());
		for (WebElement e : eleLinks) {
			String text = e.getText();
			System.out.println(text);
			if (text.equals(value)) {
				System.out.println(value + " is present in the languagelink");
				e.click();
				break;
			}
		}
	}

	public List<String> getElementsLinkonSpecificSectionandPrint(By locator) {
		List<WebElement> eleLinks = getElements(locator);
		List<String> actualList = new ArrayList<String>();
		System.out.println(eleLinks.size());
		for (WebElement e : eleLinks) {
			String text = e.getText();
			actualList.add(text);
		}
		return actualList;
	}

	/******************** WebTable Handling ************************/

	public void printStaticWebTable(By rowSize, By ColSize, String beforeXpath, String afterXpath) {
		int rowLen = getElements(rowSize).size();
		int colLen = driver.findElements(ColSize).size();

		for (int row = 2; row <= rowLen; row++) {
			for (int col = 1; col <= colLen; col++) {
				String xpath = beforeXpath + row + afterXpath + col + "]";
				String text = getElement(By.xpath(xpath)).getText();
				System.out.print(text + "  ");
			}
			System.out.println();
		}
	}

	/************* Action Utility ******************/

	public void doMoveToElement(By locator) {
		Actions act = new Actions(driver);
		act.moveToElement(getElement(locator)).build().perform();

	}

	public void doClickonChildMenufromParent(By parentLocator, By childLocator) throws InterruptedException {
		doContextClick(parentLocator);
		Thread.sleep(3000);
		getElement(childLocator).click();
	}

	public void doContextClick(By locator) {
		WebElement rightClickBtn = getElement(locator);
		Actions act = new Actions(driver);
		act.contextClick(rightClickBtn).build().perform();
	}

	public void doClickonContectClickElement(By rightClickBtn, By eleLocator) {
		doContextClick(rightClickBtn);
		WebElement pasteBtn = getElement(eleLocator);
		pasteBtn.click();
	}

	public void doActionSendKeysonActiveElement(By locator, String value) {
		Actions act = new Actions(driver);
		act.click(getElement(locator)).sendKeys(value).build().perform();
	}

	public void doActionSendKeys(By locator, String value) {
		Actions act = new Actions(driver);
		act.sendKeys(getElement(locator), value).build().perform();
	}

	public void doActionClick(By locator) {
		Actions act = new Actions(driver);
		act.click(getElement(locator)).build().perform();
	}

	/***************** Waits Utility ***********************/

	public WebElement presenceOfElementLocated(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	public List<WebElement> presenceOfElementsLocated(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	}

	public void doClear(By locator) {
		getElement(locator).clear();
	}
	public void doSendKeysWithWait(By locator, int timeout, String text) {
		doClear(locator);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.presenceOfElementLocated(locator)).sendKeys(text);

	}

	public void doSendKeysWithWait(By locator, int timeout, String text, long intervaltime) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout), Duration.ofMillis(intervaltime));
		wait.until(ExpectedConditions.presenceOfElementLocated(locator)).sendKeys(text);

	}

	public void doClickWithWait(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.presenceOfElementLocated(locator)).click();
	}

	public void doClickWithWait(By locator, int timeout, long intervalTime) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout), Duration.ofMillis(intervalTime));
		wait.until(ExpectedConditions.presenceOfElementLocated(locator)).click();
	}

	public WebElement visibilityOfElementLocated(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public List<WebElement> visibilityOfElementsLocated(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}

	public WebElement isElementVisible(By locator, int timeOut) {

		WebElement element = null;
		int attempt = 0;

		while (attempt < timeOut) {
			try {
				element = driver.findElement(locator);
				break;
			} catch (NoSuchElementException e) {
				System.out.println("Element is not present");
			}

			try {
				Thread.sleep(timeOut);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			attempt++;
		}

		if (element == null) {
			try {
				throw new Exception("NOSUCHELEMENTEXCEPTION");// to handle custome exception
			} catch (Exception e) {
				System.out.println("Element is not present");
			}
		}
		return element;

	}

}
