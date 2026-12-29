// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("kafka_topics.live_topics.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"drift":"unmanaged","internal":false,"name":"sample","partitions":-2147483648,"replication_factor":123456789}],"limit":9007199254740993,"page":-9007199254740993,"reachability":"unreachable","total":-9007199254740993}',
  });
  await client.kafkaTopics.liveTopics.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics",
  ]);
});

test("kafka_topics.live_topics.adopt", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaTopics.liveTopics.adopt(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "topic_name"
  );
  assert.deepEqual(requests, [
    "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/adopt",
  ]);
});

test("kafka_topics.live_topics.list_configs", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"configs":[{"name":"sample","read_only":false,"sensitive":true,"source":"sample"}]}',
  });
  await client.kafkaTopics.liveTopics.listConfigs(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "topic_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/configs",
  ]);
});
