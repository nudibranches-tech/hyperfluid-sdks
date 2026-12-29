// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateKafkaHfTopicRequestSerializer,
  UpdateKafkaHfTopicRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("kafka_topics.topics.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.kafkaTopics.topics.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics",
  ]);
});

test("kafka_topics.topics.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaTopics.topics.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateKafkaHfTopicRequestSerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics",
  ]);
});

test("kafka_topics.topics.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaTopics.topics.retrieve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_topics.topics.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.kafkaTopics.topics.delete(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_topics.topics.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"config":{"alpha":"sample"},"created_at":"2024-03-15T10:30:45.123+02:00","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","partitions":-2147483648,"status":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaTopics.topics.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateKafkaHfTopicRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/topics/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
