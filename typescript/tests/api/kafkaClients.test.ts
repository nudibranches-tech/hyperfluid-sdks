// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  UpdateKafkaHfClientRequestSerializer,
  CreateKafkaHfClientRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("kafka_clients.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"pending","role":"connect","secret_revealable":false,"secret_version":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaClients.retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_clients.delete", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.kafkaClients.delete("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "DELETE /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_clients.update", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"pending","role":"connect","secret_revealable":false,"secret_version":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaClients.update(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    UpdateKafkaHfClientRequestSerializer.parse(parseJson("{}"))
  );
  assert.deepEqual(requests, [
    "PATCH /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6",
  ]);
});

test("kafka_clients.retrieve_connection_info", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"audience":"sample","cluster_ca_available":false,"granted_topics":["sample"],"sasl_mechanism":"sample","security_protocol":"sample"}',
  });
  await client.kafkaClients.retrieveConnectionInfo(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/connection-info",
  ]);
});

test("kafka_clients.list_kafka_service_clients", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"created_at":"2023-12-31T23:59:59.999-05:30","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"ready","role":"console","secret_revealable":false,"secret_version":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}],"limit":9007199254740993,"page":-9007199254740993,"total":9007199254740993}',
  });
  await client.kafkaClients.listKafkaServiceClients(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/clients",
  ]);
});

test("kafka_clients.create_kafka_service_client", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","id":"00000000-0000-0000-0000-000000000000","kafka_service_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","phase":"pending","role":"connect","secret_revealable":false,"secret_version":-2147483648,"updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.kafkaClients.createKafkaServiceClient(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateKafkaHfClientRequestSerializer.parse(parseJson('{"name":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/clients",
  ]);
});
