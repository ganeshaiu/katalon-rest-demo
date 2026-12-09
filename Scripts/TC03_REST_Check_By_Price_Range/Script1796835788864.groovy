import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import java.net.URLEncoder

import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

import internal.GlobalVariable as GlobalVariable

int minPrice = 20000
int maxPrice = 35000
def groceryList = findTestData('Data Files/API_Test_Data')

int row = (1..groceryList.getRowNumbers()).find {
	int p = groceryList.getValue('unitPrice', it) as int
	p >= minPrice && p <= maxPrice
} ?: 0
assert row > 0 : "No product in price range ${minPrice}..${maxPrice}"

String sku = groceryList.getValue('sku', row)
String name = groceryList.getValue('name', row)
String category = groceryList.getValue('category', row)
String status = groceryList.getValue('status', row)
int unitPrice = groceryList.getValue('unitPrice', row) as int
int quantity = groceryList.getValue('quantity', row) as int
String unit = groceryList.getValue('unit', row)

// Produce grocery item
def postResponse = WS.sendRequest(findTestObject('Object Repository/REST_API/POST_Create_Object', [
	'baseUrl'  : GlobalVariable.BASE_API_URL,
	'sku'      : sku,
	'name'     : name,
	'category' : category,
	'status'   : status,
	'unitPrice': unitPrice,
	'quantity' : quantity,
	'unit'     : unit
]))
WS.verifyResponseStatusCode(postResponse, 200)
String itemId = WS.getElementPropertyValue(postResponse, 'id')

// Consume and verify unit price is within range
def getResponse = WS.sendRequest(findTestObject('Object Repository/REST_API/GET_Object_By_Id', [
	'baseUrl' : GlobalVariable.BASE_API_URL,
	'objectId': itemId,
	'sku'     : sku,
	'status'  : status,
	'category': URLEncoder.encode(category, 'UTF-8'),
	'minPrice': minPrice,
	'maxPrice': maxPrice
]))
WS.verifyResponseStatusCode(getResponse, 200)

int actualPrice = WS.getElementPropertyValue(getResponse, 'data.unit_price') as int
assert actualPrice >= minPrice && actualPrice <= maxPrice : "unit_price ${actualPrice} outside [${minPrice}..${maxPrice}]"

// Clean up
def deleteResponse = WS.sendRequest(findTestObject('Object Repository/REST_API/DELETE_Object_By_Id', [
	'baseUrl' : GlobalVariable.BASE_API_URL,
	'objectId': itemId
]))
WS.verifyResponseStatusCode(deleteResponse, 200)
