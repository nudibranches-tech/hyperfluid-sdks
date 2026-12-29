// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, ProduceKafkaMessageRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("kafka_messages.create_kafka_service_live_topic_message", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"offset":-9007199254740993,"partition":123456789,"timestamp_ms":-9007199254740993}',
  });
  await client.kafkaMessages.createKafkaServiceLiveTopicMessage(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "topic_name",
    ProduceKafkaMessageRequestSerializer.parse(
      parseJson('{"value":"sample","value_encoding":"json"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/live-topics/topic_name/messages",
  ]);
});
