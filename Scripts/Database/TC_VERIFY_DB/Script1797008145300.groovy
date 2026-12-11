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


import java.sql.Connection
import java.sql.DriverManager
import java.sql.ResultSet
import java.sql.Statement

String dbUrl = "jdbc:postgresql://localhost:5432/backend_api"
String dbUser = "postgres"
String dbPassword = "izindulu"

Connection connection = null
Statement statement = null
ResultSet resultSet = null

try {
	Class.forName("org.postgresql.Driver")

	connection = DriverManager.getConnection(
		dbUrl,
		dbUser,
		dbPassword
	)

	println("PostgreSQL connection successful!")

	statement = connection.createStatement()

	resultSet = statement.executeQuery(
		"SELECT current_database(), current_user"
	)

	if (resultSet.next()) {
		println("Database: " + resultSet.getString(1))
		println("User: " + resultSet.getString(2))
	}

	assert connection.isValid(5)

	println("DATABASE CONNECTION: PASSED")

} finally {
	if (resultSet != null) resultSet.close()
	if (statement != null) statement.close()
	if (connection != null) connection.close()
}
