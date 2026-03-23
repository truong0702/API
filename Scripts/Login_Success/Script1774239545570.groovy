import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

// Lấy request
TestObject request = ObjectRepository.findTestObject('Object Repository/Login_API')

// Gửi request
def response = WS.sendRequest(request)

// Check status
WS.verifyResponseStatusCode(response, 200)

// Lấy body
def responseBody = response.getResponseBodyContent()

println(responseBody)

// Check thành công
assert responseBody.contains("Dashboard")