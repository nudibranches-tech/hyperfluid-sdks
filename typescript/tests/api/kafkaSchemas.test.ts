// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("kafka_schemas.list_kafka_service_live_topic_schemas", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: "{}",
  });
  await client.kafkaSchemas.listKafkaServiceLiveTopicSchemas(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "topic_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/schemas",
  ]);
});
