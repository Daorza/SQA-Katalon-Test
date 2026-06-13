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

WebUI.navigateToUrl('http://localhost:8000/')

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Login  Library Booking App/input_Masukkan Email atau Nomor Induk'), 
    'joko.widodo@pnj.ac.id')

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Login  Library Booking App/input_Masukkan Kata Sandi'))

WebUI.setEncryptedText(findTestObject('TC-02-Booking Time Exceed/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 
    '8SQVv/p9jVTHLrggi8kCzw==')

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Login  Library Booking App/button_Masuk ke akun'))

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Dashboard  Library Booking App/a_Cari Ruangan'))

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Daftar Ruangan  Library Booking App/a_Lihat Detail Ruangan'))

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_tanggal_penggunaan_ruang'), 
    '2026-06-13')

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_waktu_mulai'), '08:49')

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_waktu_selesai'), 
    '09:49')

WebUI.selectOptionByValue(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/select_Tujuan Penggunaan'), 
    'Latihan Bahasa Asing', false)

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_waktu_mulai'), '10:49')

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/form_Tanggal Penggunaan'))

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/button_Buat Draft Booking'))

WebUI.openBrowser('')

WebUI.navigateToUrl('http://localhost:8000/')

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Login  Library Booking App/input_Masukkan Email atau Nomor Induk'), 
    'joko.widodo@pnj.ac.id')

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Login  Library Booking App/input_Masukkan Kata Sandi'))

WebUI.setEncryptedText(findTestObject('TC-02-Booking Time Exceed/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 
    '8SQVv/p9jVTHLrggi8kCzw==')

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Login  Library Booking App/button_Masuk ke akun'))

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Dashboard  Library Booking App/a_Cari Ruangan'))

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Daftar Ruangan  Library Booking App/a_Lihat Detail Ruangan'))

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_tanggal_penggunaan_ruang'), 
    '2026-06-13')

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_waktu_mulai'), '08:49')

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_waktu_selesai'), 
    '09:49')

WebUI.selectOptionByValue(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/select_Tujuan Penggunaan'), 
    'Latihan Bahasa Asing', false)

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_waktu_mulai'), '10:49')

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/form_Tanggal Penggunaan'))

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/button_Buat Draft Booking'))

WebUI.openBrowser('')

WebUI.navigateToUrl('http://localhost:8000/')

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Login  Library Booking App/input_Masukkan Email atau Nomor Induk_1'), 
    'joko.widodo@pnj.ac.id')

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Login  Library Booking App/input_Masukkan Kata Sandi_1'))

WebUI.setEncryptedText(findTestObject('TC-02-Booking Time Exceed/Page_Login  Library Booking App/input_Masukkan Kata Sandi_1'), 
    '8SQVv/p9jVTHLrggi8kCzw==')

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Login  Library Booking App/button_Masuk ke akun_1'))

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Dashboard  Library Booking App/a_Cari Ruangan_1'))

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Daftar Ruangan  Library Booking App/a_Lihat Detail Ruangan_1'))

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_tanggal_penggunaan_ruang_1'), 
    '2026-06-15')

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_waktu_mulai_1'), 
    '08:53')

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_waktu_selesai_1'), 
    '09:53')

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_waktu_selesai_1'))

WebUI.setText(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_waktu_mulai_1'), 
    '10:53')

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/input_waktu_selesai_1'))

WebUI.selectOptionByValue(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/select_Tujuan Penggunaan_1'), 
    'Presentasi Tugas', false)

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/button_Buat Draft Booking_1'))

WebUI.click(findTestObject('TC-02-Booking Time Exceed/Page_Detail Ruangan  Library Booking App/label_'))

