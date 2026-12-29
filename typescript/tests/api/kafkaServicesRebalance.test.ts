// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, ApproveKafkaRebalanceRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("kafka_services.rebalance.retrieve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"state":"sample"}',
  });
  await client.kafkaServices.rebalance.retrieve("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance",
  ]);
});

test("kafka_services.rebalance.create", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"state":"sample"}',
  });
  await client.kafkaServices.rebalance.create("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance",
  ]);
});

test("kafka_services.rebalance.approve", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"state":"sample"}',
  });
  await client.kafkaServices.rebalance.approve(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    ApproveKafkaRebalanceRequestSerializer.parse(parseJson('{"request_id":"sample"}'))
  );
  assert.deepEqual(requests, [
    "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/rebalance/approve",
  ]);
});
