package com.grocery.kafka

import java.time.Duration
import java.util.Collections
import java.util.Properties

import org.apache.kafka.clients.consumer.ConsumerConfig
import org.apache.kafka.clients.consumer.ConsumerRecord
import org.apache.kafka.clients.consumer.ConsumerRecords
import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.common.serialization.StringDeserializer

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.util.KeywordUtil

import groovy.json.JsonSlurper

class KafkaConsumerHelper {

	@Keyword
	List<Map<String, Object>> consumeMessages(
			String bootstrapServers,
			String topic,
			String groupId,
			int timeoutSeconds,
			int maxMessages = 0) {

		Properties props = buildConsumerProperties(bootstrapServers, groupId)
		List<Map<String, Object>> consumedRecords = []
		KafkaConsumer<String, String> consumer = new KafkaConsumer<>(props)

		try {
			consumer.subscribe(Collections.singletonList(topic))
			long deadline = System.currentTimeMillis() + (timeoutSeconds * 1000L)

			KeywordUtil.logInfo("Subscribed to topic '${topic}' on ${bootstrapServers} (group=${groupId})")

			while (System.currentTimeMillis() < deadline) {
				ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(500))
				for (ConsumerRecord<String, String> record : records) {
					consumedRecords.add([
						key      : record.key(),
						value    : record.value(),
						partition: record.partition(),
						offset   : record.offset(),
						timestamp: record.timestamp()
					])
					KeywordUtil.logInfo("Received offset=${record.offset()} key=${record.key()} value=${record.value()}")

					if (maxMessages > 0 && consumedRecords.size() >= maxMessages) {
						return consumedRecords
					}
				}
			}
		} finally {
			consumer.close()
		}

		return consumedRecords
	}

	@Keyword
	void verifyOrdersFromTestData(
			String bootstrapServers,
			String topic,
			String groupId,
			int timeoutSeconds,
			TestData expectedData) {

		List<Map<String, String>> expectedEvents = []
		for (int row = 1; row <= expectedData.getRowNumbers(); row++) {
			expectedEvents.add([
				orderId     : expectedData.getValue('orderId', row),
				eventType   : expectedData.getValue('eventType', row),
				status      : expectedData.getValue('status', row),
				storeSection: expectedData.getValue('storeSection', row),
				totalAmount : expectedData.getValue('totalAmount', row)
			])
		}
		consumeAndVerifyExpectedEvents(bootstrapServers, topic, groupId, timeoutSeconds, expectedEvents)
	}

	@Keyword
	void consumeAndVerifyExpectedEvents(
			String bootstrapServers,
			String topic,
			String groupId,
			int timeoutSeconds,
			List<Map<String, String>> expectedEvents) {

		if (expectedEvents == null || expectedEvents.isEmpty()) {
			KeywordUtil.markFailedAndStop('Expected events list is empty')
		}

		// Append timestamp so each test run starts from earliest offset
		String runGroupId = "${groupId}-${System.currentTimeMillis()}"
		List<Map<String, Object>> rawRecords = consumeMessages(
				bootstrapServers,
				topic,
				runGroupId,
				timeoutSeconds,
				0
		)

		if (rawRecords.isEmpty()) {
			KeywordUtil.markFailedAndStop("No messages received from '${topic}' within ${timeoutSeconds}s")
		}

		JsonSlurper slurper = new JsonSlurper()
		Map<String, Map> eventsByOrderId = [:]

		for (Map<String, Object> rec : rawRecords) {
			try {
				def parsed = slurper.parseText(rec.value as String)
				if (parsed instanceof Map && parsed.orderId) {
					eventsByOrderId[parsed.orderId.toString()] = parsed as Map
				}
			} catch (Exception e) {
				KeywordUtil.logInfo("Skipping non-JSON message at offset ${rec.offset}: ${e.message}")
			}
		}

		List<String> failures = []
		for (Map<String, String> expected : expectedEvents) {
			String orderId = expected.orderId
			Map actual = eventsByOrderId[orderId]

			if (actual == null) {
				failures.add("Missing event for orderId=${orderId}")
				continue
			}

			if (actual.eventType?.toString() != expected.eventType) {
				failures.add("orderId=${orderId}: expected eventType=${expected.eventType}, got ${actual.eventType}")
			}
			if (actual.status?.toString() != expected.status) {
				failures.add("orderId=${orderId}: expected status=${expected.status}, got ${actual.status}")
			}
			if (actual.storeSection?.toString() != expected.storeSection) {
				failures.add("orderId=${orderId}: expected storeSection=${expected.storeSection}, got ${actual.storeSection}")
			}
			if (new BigDecimal(actual.totalAmount.toString()).compareTo(new BigDecimal(expected.totalAmount)) != 0) {
				failures.add("orderId=${orderId}: expected totalAmount=${expected.totalAmount}, got ${actual.totalAmount}")
			}
		}

		if (!failures.isEmpty()) {
			KeywordUtil.markFailedAndStop("Kafka verification failed:\n - " + failures.join('\n - '))
		}

		KeywordUtil.markPassed("Verified ${expectedEvents.size()} grocery order events from '${topic}'")
	}

	private static Properties buildConsumerProperties(String bootstrapServers, String groupId) {
		Properties props = new Properties()
		props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers)
		props.put(ConsumerConfig.GROUP_ID_CONFIG, groupId)
		props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName())
		props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName())
		props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, 'earliest')
		props.put(ConsumerConfig.ENABLE_AUTO_COMMIT_CONFIG, 'true')
		return props
	}
}
