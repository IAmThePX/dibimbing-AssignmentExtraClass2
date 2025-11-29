import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement
import java.util.Collections

// Buka browser dan login terlebih dahulu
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

// Klik dropdown sorting
WebUI.waitForElementClickable(findTestObject('Sort/dropdown_sort'), 10)

WebUI.selectOptionByValue(findTestObject('Sort/dropdown_sort'), 'lohi', false)

// opsi 'lohi' = Price (low to high), 'hilo' = Price (high to low)
// Ambil semua harga produk setelah sorting
List<WebElement> priceElements = WebUI.findWebElements(findTestObject('Sort/label_prices'), 10)

List<Double> prices = new ArrayList()

for (WebElement el : priceElements) {
    String priceText = el.getText().replace('$', '')

    prices.add(Double.parseDouble(priceText))
}

// Assertion: pastikan list harga sudah terurut ascending
List<Double> sortedPrices = new ArrayList(prices)

Collections.sort(sortedPrices)

WebUI.verifyEqual(prices, sortedPrices)

// Tutup browser
WebUI.closeBrowser()

