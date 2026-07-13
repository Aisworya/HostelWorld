import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import internal.GlobalVariable

import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType

import org.openqa.selenium.Keys
import org.openqa.selenium.WebElement

import com.kms.katalon.core.webui.common.WebUiCommonHelper

//--------------------------------------------------
// Open Browser
//--------------------------------------------------

WebUI.openBrowser('')
WebUI.maximizeWindow()
WebUI.navigateToUrl(GlobalVariable.URL)

//--------------------------------------------------
// Wait for Home Page
//--------------------------------------------------

WebUI.waitForElementVisible(findTestObject('SearchPage/txt_Search'),30)

//--------------------------------------------------
// Enter Destination
//--------------------------------------------------

WebUI.click(findTestObject('SearchPage/txt_Search'))

WebUI.setText(findTestObject('SearchPage/txt_Search'),'Bangkok')

WebUI.delay(2)

//--------------------------------------------------
// Select Bangkok (and vicinity)
//--------------------------------------------------

TestObject bangkok = new TestObject()

bangkok.addProperty(
    "xpath",
    ConditionType.EQUALS,
    "//div[contains(@class,'option')]//span[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'bangkok') and contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'vicinity')]"
)

WebUI.waitForElementVisible(bangkok,20)

WebElement city =
WebUiCommonHelper.findWebElement(bangkok,20)

WebUI.executeJavaScript(
"arguments[0].click();",
Arrays.asList(city)
)

WebUI.delay(2)

//--------------------------------------------------
// Close autosuggest if still open
//--------------------------------------------------

WebUI.sendKeys(findTestObject('SearchPage/txt_Search'),
Keys.chord(Keys.ESCAPE))

WebUI.delay(1)

//--------------------------------------------------
// Open Calendar
//--------------------------------------------------

TestObject calendar = new TestObject()

calendar.addProperty(
"xpath",
ConditionType.EQUALS,
"//div[contains(@class,'datepicker')]"
)

WebUI.click(calendar)

WebUI.delay(2)

//--------------------------------------------------
// Move until October 2026
//--------------------------------------------------

TestObject monthHeader = new TestObject()

monthHeader.addProperty(
"xpath",
ConditionType.EQUALS,
"//span[contains(@class,'month-name')]"
)

TestObject nextButton = new TestObject()

nextButton.addProperty(
"xpath",
ConditionType.EQUALS,
"//button[@aria-label='Next month']"
)

for(int i=0;i<12;i++){

String month =
WebUI.getText(monthHeader)

if(month.contains("October 2026"))
break

WebUI.click(nextButton)

WebUI.delay(1)

}

//--------------------------------------------------
// Select Checkin
//--------------------------------------------------

TestObject checkin = new TestObject()

checkin.addProperty(
"xpath",
ConditionType.EQUALS,
"(//span[contains(@class,'date-value') and normalize-space()='29'])[1]"
)

WebUI.waitForElementClickable(checkin,20)

WebUI.executeJavaScript(
"arguments[0].click();",
Arrays.asList(WebUiCommonHelper.findWebElement(checkin,20))
)

//--------------------------------------------------
// Select Checkout
//--------------------------------------------------

TestObject checkout = new TestObject()

checkout.addProperty(
"xpath",
ConditionType.EQUALS,
"(//span[contains(@class,'date-value') and normalize-space()='30'])[1]"
)

WebUI.waitForElementClickable(checkout,20)

WebUI.executeJavaScript(
"arguments[0].click();",
Arrays.asList(WebUiCommonHelper.findWebElement(checkout,20))
)

WebUI.delay(1)

//--------------------------------------------------
// Room Picker
//--------------------------------------------------

WebUI.click(findTestObject('SearchPage/roomPicker'))

WebUI.delay(1)

//--------------------------------------------------
// Adults = 1
//--------------------------------------------------

WebUI.click(findTestObject('SearchPage/btn_DecreaseAdult'))

WebUI.delay(1)

//--------------------------------------------------
// Close Room Picker
//--------------------------------------------------

WebUI.sendKeys(findTestObject('SearchPage/txt_Search'),
Keys.chord(Keys.ESCAPE))

WebUI.delay(1)

//--------------------------------------------------
// Search
//--------------------------------------------------

WebUI.click(findTestObject('SearchPage/btn_Search'))

WebUI.waitForPageLoad(60)

println("Search completed successfully.")