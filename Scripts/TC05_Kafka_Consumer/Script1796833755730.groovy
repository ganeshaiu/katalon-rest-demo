import static com.kms.katalon.core.testdata.TestDataFactory.findTestData

import internal.GlobalVariable as GlobalVariable

def expectedOrders = findTestData('Data Files/Kafka_Expected_Events')

// Consume messages from Kafka and verify each expected grocery order
CustomKeywords.'com.grocery.kafka.KafkaConsumerHelper.verifyOrdersFromTestData'(
	GlobalVariable.KAFKA_BOOTSTRAP_SERVERS,
	GlobalVariable.KAFKA_TOPIC,
	GlobalVariable.KAFKA_GROUP_ID,
	GlobalVariable.KAFKA_POLL_TIMEOUT_SEC,
	expectedOrders
)
