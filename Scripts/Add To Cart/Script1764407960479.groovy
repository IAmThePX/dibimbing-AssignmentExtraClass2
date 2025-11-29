import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// Buka browser dan login
WebUI.openBrowser('')

WebUI.navigateToUrl('https://www.saucedemo.com/')

WebUI.setText(findTestObject('Login/input_username'), 'standard_user')

WebUI.setText(findTestObject('Login/input_password'), 'secret_sauce')

WebUI.click(findTestObject('Login/button_login'))

WebUI.waitForElementVisible(findTestObject('Login/text_products'), 5)

// Klik tombol Add to Cart untuk produk Sauce Labs Backpack
WebUI.waitForElementClickable(findTestObject('Add To Cart/button_add_to_cart'), 5)

WebUI.click(findTestObject('Add To Cart/button_add_to_cart'))

// Verifikasi badge muncul (produk benar-benar masuk)
WebUI.waitForElementVisible(findTestObject('Add To Cart/cart_badge'), 5)

// Klik ikon Cart (a.shopping_cart_link)
WebUI.waitForElementClickable(findTestObject('Add To Cart/icon_cart'), 5)

WebUI.click(findTestObject('Add To Cart/icon_cart'))

WebUI.waitForPageLoad(5)

// Assertion: pastikan produk muncul di cart
WebUI.waitForElementVisible(findTestObject('Add To Cart/inventory_item'), 5)

WebUI.verifyElementText(findTestObject('Add To Cart/inventory_item'), 'Sauce Labs Backpack')

// Tutup browser
WebUI.closeBrowser()

