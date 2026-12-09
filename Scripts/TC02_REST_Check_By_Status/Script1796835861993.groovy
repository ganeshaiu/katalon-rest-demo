import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import java.net.URLEncoder

import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

import internal.GlobalVariable as GlobalVariable

String targetStatus = 'LOW_STOCK'
def groceryList = findTestData('Data Files/API_Test_Data')

int row = (1..groceryList.getRowNumbers()).find { groceryList.getValue('status', it) == targetStatus } ?: 0
assert row > 0 : "No product with status ${targetStatus} in API_Test_Data"

String sku = groceryList.getValue('sku', row)
String name = groceryList.getValue('name', row)
String category = groceryList.getValue('category', row)
int unitPrice = groceryList.getValue('unitPrice', row) as int
int quantity = groceryList.getValue('quantity', row) as int
String unit = groceryList.getValue('unit', row)

// Produce grocery item
def postResponse = WS.sendRequest(findTestObject('Object Repository/REST_API/POST_Create_Object', [
	'baseUrl'  : GlobalVariable.BASE_API_URL,
	'sku'      : sku,
	'name'     : name,
	'category' : category,
	'status'   : targetStatus,
	'unitPrice': unitPrice,
	'quantity' : quantity,
	'unit'     : unit
]))
WS.verifyResponseStatusCode(postResponse, 200)
String itemId = WS.getElementPropertyValue(postResponse, 'id')

// Consume and verify by status
def getResponse = WS.sendRequest(findTestObject('Object Repository/REST_API/GET_Object_By_Id', [
	'baseUrl' : GlobalVariable.BASE_API_URL,
	'objectId': itemId,
	'sku'     : sku,
	'status'  : targetStatus,
	'category': URLEncoder.encode(category, 'UTF-8'),
	'minPrice': unitPrice,
	'maxPrice': unitPrice
]))
WS.verifyResponseStatusCode(getResponse, 200)
WS.verifyElementPropertyValue(getResponse, 'data.status', targetStatus)
WS.verifyElementPropertyValue(getResponse, 'name', name)

// Clean up
def deleteResponse = WS.sendRequest(findTestObject('Object Repository/REST_API/DELETE_Object_By_Id', [
	'baseUrl' : GlobalVariable.BASE_API_URL,
	'objectId': itemId
]))
WS.verifyResponseStatusCode(deleteResponse, 200)
