<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description>REST Producer: Creates a new grocery item via POST /objects</description>
   <name>POST_Create_Object</name>
   <tag></tag>
   <elementGuidId>50e0977b-80dc-418e-b023-d2ab6f769657</elementGuidId>
   <selectorMethod>BASIC</selectorMethod>
   <useRalativeImagePath>false</useRalativeImagePath>
   <autoUpdateContent>false</autoUpdateContent>
   <connectionTimeout>10000</connectionTimeout>
   <followRedirects>false</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent>{
  "text": "{\n  \"name\": \"${name}\",\n  \"data\": {\n    \"sku\": \"${sku}\",\n    \"category\": \"${category}\",\n    \"status\": \"${status}\",\n    \"unit_price\": ${unitPrice},\n    \"quantity\": ${quantity},\n    \"unit\": \"${unit}\"\n  }\n}",
  "contentType": "application/json",
  "charset": "UTF-8"
}</httpBodyContent>
   <httpBodyType>text</httpBodyType>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Content-Type</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>164d2e20-960a-48fc-afaf-dadccd1d25bf</webElementGuid>
   </httpHeaderProperties>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>981f7225-c9f4-4d2d-94bb-6cffe787c6ec</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>9.0.0</katalonVersion>
   <maxResponseSize>-1</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <restRequestMethod>POST</restRequestMethod>
   <restUrl>${baseUrl}/objects</restUrl>
   <serviceType>RESTful</serviceType>
   <soapBody></soapBody>
   <soapHeader></soapHeader>
   <soapRequestMethod></soapRequestMethod>
   <soapServiceEndpoint></soapServiceEndpoint>
   <soapServiceFunction></soapServiceFunction>
   <socketTimeout>10000</socketTimeout>
   <useServiceInfoFromWsdl>true</useServiceInfoFromWsdl>
   <variables>
      <defaultValue>GlobalVariable.BASE_API_URL</defaultValue>
      <description></description>
      <id>f7428db4-e5ad-40ec-9bda-bce4f9fec3ba</id>
      <masked>false</masked>
      <name>baseUrl</name>
   </variables>
   <variables>
      <defaultValue>'SKU-ULTRA-001'</defaultValue>
      <description></description>
      <id>1b930c66-8bb6-4e2e-bdbe-b00000000007</id>
      <masked>false</masked>
      <name>sku</name>
   </variables>
   <variables>
      <defaultValue>'Susu Ultra UHT Full Cream'</defaultValue>
      <description></description>
      <id>87560390-e8b1-42ea-ad34-e96793501fa6</id>
      <masked>false</masked>
      <name>name</name>
   </variables>
   <variables>
      <defaultValue>'Dairy'</defaultValue>
      <description></description>
      <id>0340ea24-331d-42f4-b2b6-f5973c26a7b9</id>
      <masked>false</masked>
      <name>category</name>
   </variables>
   <variables>
      <defaultValue>'AVAILABLE'</defaultValue>
      <description></description>
      <id>0340ea24-331d-42f4-b2b6-f5973c26a7c0</id>
      <masked>false</masked>
      <name>status</name>
   </variables>
   <variables>
      <defaultValue>19500</defaultValue>
      <description></description>
      <id>b7b1cc75-40e6-44b6-bc91-ac05aaf11001</id>
      <masked>false</masked>
      <name>unitPrice</name>
   </variables>
   <variables>
      <defaultValue>2</defaultValue>
      <description></description>
      <id>909ea988-73fa-49e9-9ccd-d4dff72ee167</id>
      <masked>false</masked>
      <name>quantity</name>
   </variables>
   <variables>
      <defaultValue>'1 Liter'</defaultValue>
      <description></description>
      <id>047260f1-e484-4e7d-9e59-61e0eeefed4c</id>
      <masked>false</masked>
      <name>unit</name>
   </variables>
   <verificationScript>import static org.assertj.core.api.Assertions.*
import com.kms.katalon.core.testobject.RequestObject
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webservice.verification.WSResponseManager

RequestObject request = WSResponseManager.getInstance().getCurrentRequest()
ResponseObject response = WSResponseManager.getInstance().getCurrentResponse()
WS.verifyResponseStatusCode(response, 200)
</verificationScript>
   <wsdlAddress></wsdlAddress>
</WebServiceRequestEntity>
