import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Buka browser dan akses halaman login
WebUI.openBrowser('')

WebUI.navigateToUrl('https://www.saucedemo.com/')

// Tunggu field Username muncul
WebUI.waitForElementVisible(findTestObject('Login/input_username'), 10)

// Isi Username dan Password
WebUI.setText(findTestObject('Login/input_username'), 'standard_user')

WebUI.setText(findTestObject('Login/input_password'), 'secret_sauce')

// Klik tombol Login
WebUI.click(findTestObject('Login/button_login'))

// Tunggu halaman produk muncul
WebUI.waitForElementVisible(findTestObject('Login/text_products'), 10)

// Assertion: pastikan teks "Products" tampil
WebUI.verifyElementText(findTestObject('Login/text_products'), 'Products')

// Tutup browser
WebUI.closeBrowser()

