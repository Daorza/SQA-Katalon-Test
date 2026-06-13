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

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/div_Email atau Nomor Induk'))

WebUI.setText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Email atau Nomor Induk'), 
    'joko.widodo@pnj.ac.id')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'))

WebUI.setEncryptedText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 
    '8SQVv/p9jVTHLrggi8kCzw==')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/button_Masuk ke akun'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Dashboard  Library Booking App/a_Cari Ruangan'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Daftar Ruangan  Library Booking App/a_Lihat Detail Ruangan'))

WebUI.setText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Ruangan  Library Booking App/input_tanggal_penggunaan_ruang'), 
    '2026-06-15')

WebUI.setText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Ruangan  Library Booking App/input_waktu_mulai'), 
    '09:24')

WebUI.setText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Ruangan  Library Booking App/input_waktu_selesai'), 
    '10:24')

WebUI.selectOptionByValue(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Ruangan  Library Booking App/select_Tujuan Penggunaan'), 
    'Konseling Akademik', false)

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Ruangan  Library Booking App/button_Buat Draft Booking'))

WebUI.setText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Draft Booking  Library Booking App/input_NIM _ NIP _ Email'), 
    '')

WebUI.setText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Draft Booking  Library Booking App/input_NIM _ NIP _ Email'), 
    'budi.santoso@stu.pnj.ac.id')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Draft Booking  Library Booking App/button_Undang'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Draft Booking  Library Booking App/span_Logout'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Dashboard  Library Booking App/button_Ya, Keluar'))

WebUI.setText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Email atau Nomor Induk'), 
    'budi.santoso@stu.pnj.ac.id')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'))

WebUI.setEncryptedText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 
    '8SQVv/p9jVTHLrggi8kCzw==')

WebUI.sendKeys(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 
    'Keys.chord(Keys.ENTER)')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Dashboard  Library Booking App/svg_w-4 h-4 mr-1'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Draft Booking  Library Booking App/div_Peringatan'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Draft Booking  Library Booking App/span_Logout_1'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Dashboard  Library Booking App/button_Ya, Keluar'))

WebUI.setText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Email atau Nomor Induk'), 
    'joko.widodo@pnj.ac.id')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'))

WebUI.setEncryptedText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 
    '8SQVv/p9jVTHLrggi8kCzw==')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/button_Masuk ke akun'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Dashboard  Library Booking App/a_Lihat Detail'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Draft Booking  Library Booking App/button_Kirim ke Admin'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Booking  Library Booking App/span_Logout'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Dashboard  Library Booking App/button_Ya, Keluar'))

WebUI.setText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Email atau Nomor Induk'), 
    'admin@pnj.ac.id')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'))

WebUI.setEncryptedText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 
    'RAPviOqYpuxc6DrEeWVaNw==')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/button_Masuk ke akun'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Dashboard Admin  Library Booking App/span_Booking'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Kelola Booking  Library Booking App/a_Detail'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Booking  Library Booking App/button_Konfirmasi Booking'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Booking  Library Booking App/span_Logout'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Dashboard Admin  Library Booking App/button_Ya, Keluar'))

WebUI.setText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Email atau Nomor Induk'), 
    'joko.widodo@pnj.ac.id')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'))

WebUI.setEncryptedText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 
    '8SQVv/p9jVTHLrggi8kCzw==')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/button_Masuk ke akun'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Dashboard  Library Booking App/a_Lihat Detail_1'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Booking  Library Booking App/a_Reschedule Booking'))

WebUI.setText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Reschedule Booking  Library Booking App/input_tanggal_penggunaan_ruang'), 
    '2026-06-16')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Reschedule Booking  Library Booking App/button_Lanjutkan ke Konfirmasi'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Library Booking App/button_Konfirmasi Reschedule'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Booking  Library Booking App/a_Logout'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Booking  Library Booking App/span_Logout'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Dashboard  Library Booking App/button_Ya, Keluar'))

WebUI.setText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Email atau Nomor Induk'), 
    'admin@pnj.ac.id')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'))

WebUI.setEncryptedText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 
    'RAPviOqYpuxc6DrEeWVaNw==')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/button_Masuk ke akun'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Dashboard Admin  Library Booking App/span_Booking'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Kelola Booking  Library Booking App/a_Detail'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Booking  Library Booking App/button_Setujui'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Booking  Library Booking App/button_Konfirmasi Booking_1'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Booking  Library Booking App/span_Logout'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Dashboard Admin  Library Booking App/button_Ya, Keluar'))

WebUI.setText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Email atau Nomor Induk'), 
    'joko.widodo@pnj.ac.id')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'))

WebUI.setEncryptedText(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/input_Masukkan Kata Sandi'), 
    '8SQVv/p9jVTHLrggi8kCzw==')

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Login  Library Booking App/button_Masuk ke akun'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Dashboard  Library Booking App/a_Lihat Detail_1'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Detail Booking  Library Booking App/button_Batalkan Booking'))

WebUI.click(findTestObject('Automate-Booking-Reschedule-Cancel/Page_Booking Saya  Library Booking App/span_Beranda'))

