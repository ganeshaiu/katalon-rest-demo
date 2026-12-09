import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import java.net.URLEncoder

import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

import internal.GlobalVariable as GlobalVariable

String targetSku = 'SKU-ULTRA-001'
def groceryList = findTestData('Data Files/API_Test_Data')

int row = (1..groceryList.getRowNumbers()).find { groceryList.getValue('sku', it) == targetSku } ?: 0
assert row > 0 : "SKU ${targetSku} not found in API_Test_Data"

String name = groceryList.getValue('name', row)
String category = groceryList.getValue('category', row)
String status = groceryList.getValue('status', row)
int unitPrice = groceryList.getValue('unitPrice', row) as int
int quantity = groceryList.getValue('quantity', row) as int
String unit = groceryList.getValue('unit', row)

// Produce grocery item
def postResponse = WS.sendRequest(findTestObject('Object Repository/REST_API/POST_Create_Object', [
	'baseUrl'  : GlobalVariable.BASE_API_URL,
	'sku'      : targetSku,
	'name'     : name,
	'category' : category,
	'status'   : status,
	'unitPrice': unitPrice,
	'quantity' : quantity,
	'unit'     : unit
]))
WS.verifyResponseStatusCode(postResponse, 200)
String itemId = WS.getElementPropertyValue(postResponse, 'id')

// Consume and verify by SKU
def getResponse = WS.sendRequest(findTestObject('Object Repository/REST_API/GET_Object_By_Id', [
	'baseUrl' : GlobalVariable.BASE_API_URL,
	'objectId': itemId,
	'sku'     : targetSku,
	'status'  : status,
	'category': URLEncoder.encode(category, 'UTF-8'),
	'minPrice': unitPrice,
	'maxPrice': unitPrice
]))
WS.verifyResponseStatusCode(getResponse, 200)
WS.verifyElementPropertyValue(getResponse, 'data.sku', targetSku)
WS.verifyElementPropertyValue(getResponse, 'name', name)

// Clean up
def deleteResponse = WS.sendRequest(findTestObject('Object Repository/REST_API/DELETE_Object_By_Id', [
	'baseUrl' : GlobalVariable.BASE_API_URL,
	'objectId': itemId
]))
WS.verifyResponseStatusCode(deleteResponse, 200)
