// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UpdateKafkaHfServiceRequestSerializer,
  CreateKafkaHfServiceRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("kafka_services.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"authorization":"grants","broker_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","min_insync_replicas":-123456789,"name":"sample","replication_factor":-2147483648,"schema_registry_enabled":false,"slug":"sample","status":"sample","storage_size_gb":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaServices.retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_services.delete_kafka_hf_service", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.kafkaServices.deleteKafkaHfService("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_services.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"authorization":"grants","broker_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","min_insync_replicas":-123456789,"name":"sample","replication_factor":-2147483648,"schema_registry_enabled":false,"slug":"sample","status":"sample","storage_size_gb":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaServices.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateKafkaHfServiceRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_services.retrieve_cluster_ca", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"pem":"sample"}',
  });
  await client.kafkaServices.retrieveClusterCa("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/cluster-ca",
  ]);
});

test("kafka_services.retrieve_metadata", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: "{}",
  });
  await client.kafkaServices.retrieveMetadata("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/metadata",
  ]);
});

test("kafka_services.node_pool_migration", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"phase":"sample"}',
  });
  await client.kafkaServices.nodePoolMigration("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/node-pool-migration",
  ]);
});

test("kafka_services.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"authorization":"grants","broker_replicas":2147483647,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"00000000-0000-0000-0000-000000000000","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","min_insync_replicas":-123456789,"name":"sample","replication_factor":2147483647,"schema_registry_enabled":true,"slug":"sample","status":"sample","storage_size_gb":-123456789,"updated_at":"2024-03-15T10:30:45.123+02:00"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.kafkaServices.list(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services",
  ]);
});

test("kafka_services.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"authorization":"grants","broker_replicas":-2147483648,"created_at":"2023-12-31T23:59:59.999-05:30","description":"sample","harbor_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","min_insync_replicas":-123456789,"name":"sample","replication_factor":-2147483648,"schema_registry_enabled":false,"slug":"sample","status":"sample","storage_size_gb":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaServices.create(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateKafkaHfServiceRequestSerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services",
  ]);
});

test("kafka_services.delete_kafka_hf_service_by_harbor", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.kafkaServices.deleteKafkaHfServiceByHarbor(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});
