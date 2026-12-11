import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.url)

WebUI.verifyElementVisible(findTestObject('Object Repository/LoginScreen/input_email'), FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementVisible(findTestObject('Object Repository/LoginScreen/input_password'), FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementVisible(findTestObject('Object Repository/LoginScreen/button_Login'), FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementVisible(findTestObject('Object Repository/LoginScreen/a_Sign up now'), FailureHandling.STOP_ON_FAILURE)

WebUI.takeFullPageScreenshot(FailureHandling.STOP_ON_FAILURE)

WebUI.setText(findTestObject('LoginScreen/input_email'), findTestData('Login/LoginData').getValue('email', 1))

WebUI.setText(findTestObject('LoginScreen/input_password'), findTestData('Login/LoginData').getValue('password', 1))

WebUI.takeFullPageScreenshot(FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('LoginScreen/button_Login'))

WebUI.verifyElementVisible(findTestObject('DashboardScreen/lable_account_email'), FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementVisible(findTestObject('DashboardScreen/lable_role'), FailureHandling.STOP_ON_FAILURE)

String actualText = WebUI.getText(findTestObject('DashboardScreen/lable_role'))

assert actualText == 'admin'

WebUI.verifyElementText(findTestObject('DashboardScreen/lable_role'), actualText)

WebUI.takeFullPageScreenshot(FailureHandling.STOP_ON_FAILURE)

WebUI.closeBrowser()

