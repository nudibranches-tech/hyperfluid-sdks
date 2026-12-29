// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UpdateKafkaHfReplicationRequestSerializer,
  CreateKafkaHfReplicationRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("kafka_replication.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"connectors":[{"name":"sample","state":"sample","tasks":[{"id":-2147483648,"state":"sample"}]}],"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","phase":"pending","source_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","topics_pattern":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaReplication.retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_replication.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.kafkaReplication.delete("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_replication.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"connectors":[{"name":"sample","state":"sample","tasks":[{"id":-2147483648,"state":"sample"}]}],"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","phase":"pending","source_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","topics_pattern":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaReplication.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateKafkaHfReplicationRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/kafka-replications/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_replication.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"connectors":[{"name":"sample","state":"sample","tasks":[{"id":123456789,"state":"sample"}]}],"created_at":"2023-12-31T23:59:59.999-05:30","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","phase":"running","source_kafka_service_id":"00000000-0000-0000-0000-000000000000","target_kafka_service_id":"00000000-0000-0000-0000-000000000000","topics_pattern":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.kafkaReplication.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-replications",
  ]);
});

test("kafka_replication.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"connectors":[{"name":"sample","state":"sample","tasks":[{"id":-2147483648,"state":"sample"}]}],"created_at":"2024-03-15T10:30:45.123+02:00","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","phase":"pending","source_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","topics_pattern":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaReplication.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateKafkaHfReplicationRequestSerializer.parse(
      parseJson(
        '{"name":"sample","source_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","target_kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","topics_pattern":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-replications",
  ]);
});
