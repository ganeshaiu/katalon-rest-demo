<?xml version="1.0" encoding="UTF-8"?>
<WebServiceRequestEntity>
   <description>REST Consumer: Consumes a created device object via GET /objects/{id}</description>
   <name>GET_Object_By_Id</name>
   <tag></tag>
   <elementGuidId>6b6fc020-7f1d-42e7-9922-89e55f2837cf</elementGuidId>
   <selectorMethod>BASIC</selectorMethod>
   <useRalativeImagePath>false</useRalativeImagePath>
   <autoUpdateContent>true</autoUpdateContent>
   <connectionTimeout>10000</connectionTimeout>
   <followRedirects>false</followRedirects>
   <httpBody></httpBody>
   <httpBodyContent></httpBodyContent>
   <httpBodyType></httpBodyType>
   <httpHeaderProperties>
      <isSelected>true</isSelected>
      <matchCondition>equals</matchCondition>
      <name>Accept</name>
      <type>Main</type>
      <value>application/json</value>
      <webElementGuid>38f352d4-95c9-43ac-9824-14c564ebe6c6</webElementGuid>
   </httpHeaderProperties>
   <katalonVersion>9.0.0</katalonVersion>
   <maxResponseSize>-1</maxResponseSize>
   <migratedVersion>5.4.1</migratedVersion>
   <restRequestMethod>GET</restRequestMethod>
   <restUrl>${baseUrl}/objects/${objectId}?sku=${sku}&amp;status=${status}&amp;category=${category}&amp;minPrice=${minPrice}&amp;maxPrice=${maxPrice}</restUrl>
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
      <id>201f9e68-e9c3-48cf-9484-13b27e8c4dd3</id>
      <masked>false</masked>
      <name>baseUrl</name>
   </variables>
   <variables>
      <defaultValue>'1'</defaultValue>
      <description></description>
      <id>fc4ed022-0b08-4682-81dc-ab4cbb4c9c98</id>
      <masked>false</masked>
      <name>objectId</name>
   </variables>
   <variables>
      <defaultValue>'SKU-ULTRA-001'</defaultValue>
      <description></description>
      <id>4378b1b1-891c-43eb-a2bf-51a9cf3a14ac</id>
      <masked>false</masked>
      <name>sku</name>
   </variables>
   <variables>
      <defaultValue>'AVAILABLE'</defaultValue>
      <description></description>
      <id>4378b1b1-891c-43eb-a2bf-51a9cf3a14ad</id>
      <masked>false</masked>
      <name>status</name>
   </variables>
   <variables>
      <defaultValue>'Dairy'</defaultValue>
      <description></description>
      <id>4378b1b1-891c-43eb-a2bf-51a9cf3a14ae</id>
      <masked>false</masked>
      <name>category</name>
   </variables>
   <variables>
      <defaultValue>10000</defaultValue>
      <description></description>
      <id>4378b1b1-891c-43eb-a2bf-51a9cf3a14af</id>
      <masked>false</masked>
      <name>minPrice</name>
   </variables>
   <variables>
      <defaultValue>50000</defaultValue>
      <description></description>
      <id>4378b1b1-891c-43eb-a2bf-51a9cf3a14b0</id>
      <masked>false</masked>
      <name>maxPrice</name>
   </variables>
   <verificationScript>import static org.assertj.core.api.Assertions.*
import com.kms.katalon.core.testobject.ResponseObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webservice.verification.WSResponseManager

ResponseObject response = WSResponseManager.getInstance().getCurrentResponse()
WS.verifyResponseStatusCode(response, 200)
</verificationScript>
   <wsdlAddress></wsdlAddress>
</WebServiceRequestEntity>
