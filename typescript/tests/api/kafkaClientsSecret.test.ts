// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("kafka_clients.secret.reveal", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"audience":"sample","client_secret":"sample","keycloak_client_id":"sample","token_endpoint":"sample"}',
  });
  await client.kafkaClients.secret.reveal("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/secret/reveal",
  ]);
});

test("kafka_clients.secret.rotate", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.kafkaClients.secret.rotate("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/kafka-clients/3fa85f64-5717-4562-b3fc-2c963f66afa6/secret/rotate",
  ]);
});
