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
import com.github.javafaker.Faker as Faker
import java.util.Locale as Locale

import java.sql.Connection
import java.sql.DriverManager
import java.sql.PreparedStatement
import java.sql.ResultSet

// Initialize Java Faker
Faker faker = new Faker()

// Generate dummy data
String fullName = faker.name().fullName()

String emailName = fullName.replaceAll("\\s+", "")
//String email = emailName + "@example.com"
String email = "${emailName}@example.com".toLowerCase()

println("Full Name: " + fullName)
println("Email: " + email)

//String password = 'Password123'
// Display generated data
//println('======================================')
//println('       JAVA FAKER VERIFICATION')
//println('======================================')
//println('Full Name : ' + fullName)
//println('Email     : ' + email)
//println('======================================')
// Basic validation
//assert (fullName != null) && !(fullName.isEmpty())
//assert (email != null) && email.contains('@')
//
//println('STATUS: JAVA FAKER SUCCESSFULLY EXECUTED')
WebUI.openBrowser('')

WebUI.maximizeWindow()

WebUI.navigateToUrl(GlobalVariable.url)

WebUI.verifyElementVisible(findTestObject('Object Repository/LoginScreen/input_email'), FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementVisible(findTestObject('Object Repository/LoginScreen/input_password'), FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementVisible(findTestObject('Object Repository/LoginScreen/button_Login'), FailureHandling.STOP_ON_FAILURE)

WebUI.verifyElementVisible(findTestObject('Object Repository/LoginScreen/a_Sign up now'), FailureHandling.STOP_ON_FAILURE)

WebUI.click(findTestObject('LoginScreen/a_Sign up now'))

WebUI.verifyElementVisible(findTestObject('RegistrationScreen/h1_Create an account'))

WebUI.verifyElementVisible(findTestObject('RegistrationScreen/input_text'))

WebUI.verifyElementVisible(findTestObject('RegistrationScreen/input_email'))

WebUI.verifyElementVisible(findTestObject('RegistrationScreen/input_password'))

WebUI.verifyElementVisible(findTestObject('RegistrationScreen/button_Register'))

WebUI.verifyElementVisible(findTestObject('RegistrationScreen/a_Login'))

WebUI.setText(findTestObject('RegistrationScreen/input_text'), fullName)

WebUI.setText(findTestObject('RegistrationScreen/input_email'), email)

WebUI.setText(findTestObject('RegistrationScreen/input_password'), password)

WebUI.click(findTestObject('RegistrationScreen/button_Register'))

WebUI.waitForElementVisible(findTestObject('LoginScreen/button_Login'), 10)

WebUI.verifyElementVisible(findTestObject('LoginScreen/button_Login'))

WebUI.closeBrowser()




String dbUrl = "jdbc:postgresql://localhost:5432/backend_api"
String dbUser = "postgres"
String dbPassword = "izindulu"

//String registeredEmail = "johnsmith@example.com"

Connection connection = null
PreparedStatement statement = null
ResultSet resultSet = null

try {
	connection = DriverManager.getConnection(
		dbUrl, dbUser, dbPassword
	)

	String sql = """
        SELECT COUNT(*)
        FROM users
        WHERE email = ?
    """

	statement = connection.prepareStatement(sql)
	statement.setString(1, email)

	resultSet = statement.executeQuery()

	resultSet.next()

	int recordCount = resultSet.getInt(1)

	println("Email: " + email)
	println("Record Count: " + recordCount)

	assert recordCount == 1 :
		"Expected 1 record, but found " + recordCount

	println("DATABASE VALIDATION: PASSED")

} finally {
	if (resultSet != null) resultSet.close()
	if (statement != null) statement.close()
	if (connection != null) connection.close()
}


