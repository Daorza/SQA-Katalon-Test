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

WebUI.openBrowser('')

WebUI.navigateToUrl('http://localhost:8000/')

WebUI.setText(findTestObject('TC-1-Cancel Draft/Page_Login  Library Booking App/input_Masukkan Email atau Nomor Induk'), 
    'joko')

WebUI.click(findTestObject('TC-1-Cancel Draft/Page_Login  Library Booking App/input_Masukkan Kata Sandi'))

WebUI.setEncryptedText(findTestObject('TC-1-Cancel Draft/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 'mzDt3FGjb+gY07aw7AGWRgbkQRDm5aGi')

WebUI.setText(findTestObject('TC-1-Cancel Draft/Page_Login  Library Booking App/input_Masukkan Email atau Nomor Induk'), 
    'joko.widodo@pnj.ac.id')

WebUI.click(findTestObject('TC-1-Cancel Draft/Page_Login  Library Booking App/input_Masukkan Kata Sandi'))

WebUI.setEncryptedText(findTestObject('TC-1-Cancel Draft/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), '8SQVv/p9jVScEs4/2CZsLw==')

WebUI.sendKeys(findTestObject('TC-1-Cancel Draft/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 'Keys.chord(Keys.ENTER)')

WebUI.click(findTestObject('TC-1-Cancel Draft/Page_Login  Library Booking App/input_Masukkan Kata Sandi'))

WebUI.setEncryptedText(findTestObject('TC-1-Cancel Draft/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), '8SQVv/p9jVScEs4/2CZsLw==')

WebUI.sendKeys(findTestObject('TC-1-Cancel Draft/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 'Keys.chord(Keys.ENTER)')

WebUI.click(findTestObject('TC-1-Cancel Draft/Page_Login  Library Booking App/input_Masukkan Kata Sandi'))

WebUI.setEncryptedText(findTestObject('TC-1-Cancel Draft/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), '8SQVv/p9jVTHLrggi8kCzw==')

WebUI.sendKeys(findTestObject('TC-1-Cancel Draft/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 'Keys.chord(Keys.ENTER)')

WebUI.click(findTestObject('TC-1-Cancel Draft/Page_Dashboard  Library Booking App/a_Lihat Detail'))

WebUI.click(findTestObject('TC-1-Cancel Draft/Page_Draft Booking  Library Booking App/button_Hapus draft booking'))

WebUI.click(findTestObject('TC-1-Cancel Draft/Page_Booking Saya  Library Booking App/a_Beranda'))

