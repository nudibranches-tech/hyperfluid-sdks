// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  ResetKafkaConsumerGroupOffsetsRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("kafka_consumer_groups.list_kafka_service_consumer_groups", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"data":[{"group_id":"sample","members":-2147483648,"state":"sample","topics":["sample"]}],"limit":9007199254740993,"page":-9007199254740993,"reachability":"unreachable","total":-9007199254740993}',
  });
  await client.kafkaConsumerGroups.listKafkaServiceConsumerGroups(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups",
  ]);
});

test("kafka_consumer_groups.retrieve_kafka_service_consumer_group", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"group_id":"sample","members":[{"assignments":[{"partition":2147483647,"topic":"sample"}],"client_id":"sample","host":"sample","member_id":"sample"}],"offsets":[{"end_offset":-9007199254740993,"partition":-123456789,"topic":"sample"}],"protocol":"sample","state":"sample"}',
  });
  await client.kafkaConsumerGroups.retrieveKafkaServiceConsumerGroup(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "group_id"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id",
  ]);
});

test("kafka_consumer_groups.delete_kafka_service_consumer_group", async () => {
  const { client, requests } = mock({
    status: 204,
    contentType: null,
    body: "",
  });
  await client.kafkaConsumerGroups.deleteKafkaServiceConsumerGroup(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "group_id"
  );
  assert.deepEqual(requests, [
    "DELETE /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id",
  ]);
});

test("kafka_consumer_groups.offsets_reset_kafka_service_consumer_group", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"dry_run":false,"offsets":[{"new_offset":-9007199254740993,"partition":-123456789,"topic":"sample"}]}',
  });
  await client.kafkaConsumerGroups.offsetsResetKafkaServiceConsumerGroup(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "group_id",
    ResetKafkaConsumerGroupOffsetsRequestSerializer.parse(
      parseJson(
        '{"dry_run":false,"target":{"kind":"latest"},"topics":[{"topic":"sample"}]}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/consumer-groups/group_id/offsets/reset",
  ]);
});
