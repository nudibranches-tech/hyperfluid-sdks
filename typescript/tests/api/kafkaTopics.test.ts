// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("kafka_topics.retrieve_kafka_service_broker", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"brokers":[{"host":"sample","id":-2147483648,"port":2147483647}],"partition_count":9007199254740993,"reachability":"unreachable","topic_count":9007199254740993}',
  });
  await client.kafkaTopics.retrieveKafkaServiceBroker(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/broker",
  ]);
});
