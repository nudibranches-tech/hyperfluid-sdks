// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UpdateKafkaHfAccessRequestSerializer,
  CreateKafkaHfAccessRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("kafka_accesses.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","full_access":false,"grants":[{"name":"sample","operations":["delete"],"pattern_type":"literal","resource_type":"topic"}],"id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaAccesses.retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_accesses.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.kafkaAccesses.delete("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_accesses.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","full_access":false,"grants":[{"name":"sample","operations":["delete"],"pattern_type":"literal","resource_type":"topic"}],"id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaAccesses.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateKafkaHfAccessRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/kafka-accesses/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_accesses.list_kafka_service_accesses", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","full_access":true,"grants":[{"name":"sample","operations":["write"],"pattern_type":"prefixed","resource_type":"topic"}],"id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"deleting","updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.kafkaAccesses.listKafkaServiceAccesses(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/accesses",
  ]);
});

test("kafka_accesses.create_kafka_service_access", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2024-03-15T10:30:45.123+02:00","full_access":false,"grants":[{"name":"sample","operations":["delete"],"pattern_type":"literal","resource_type":"topic"}],"id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"failed","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaAccesses.createKafkaServiceAccess(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateKafkaHfAccessRequestSerializer.parse(
      parseJson('{"client_id":"00000000-0000-0000-0000-000000000000","name":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/accesses",
  ]);
});
