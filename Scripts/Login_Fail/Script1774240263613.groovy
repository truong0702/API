import com.kms.katalon.core.testobject.ObjectRepository
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS

// Lấy request
TestObject request = ObjectRepository.findTestObject('Object Repository/Login_API')

// Gửi request
def response = WS.sendRequest(request)

// Check status (vẫn 200 vì web trả HTML)
WS.verifyResponseStatusCode(response, 200)

// Lấy body
def responseBody = response.getResponseBodyContent()

println(responseBody)

// Check login thất bại
assert responseBody.contains("Wrong User Name Or Password")