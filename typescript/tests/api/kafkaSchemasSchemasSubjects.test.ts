// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  SetKafkaSchemaCompatibilityRequestSerializer,
  CheckKafkaSchemaCompatibilityRequestSerializer,
  RegisterKafkaSchemaRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("kafka_schemas.schemas.subjects.list", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"subjects":[{"compatibility":"FULL","latest_version":-2147483648,"schema_type":"json","subject":"sample"}]}',
  });
  await client.kafkaSchemas.schemas.subjects.list("3fa85f64-5717-4562-b3fc-2c963f66afa6");
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects",
  ]);
});

test("kafka_schemas.schemas.subjects.update_compatibility", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"level":"FORWARD","subject":"sample"}',
  });
  await client.kafkaSchemas.schemas.subjects.updateCompatibility(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "subject",
    SetKafkaSchemaCompatibilityRequestSerializer.parse(parseJson('{"level":"FORWARD"}'))
  );
  assert.deepEqual(requests, [
    "PUT /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/compatibility",
  ]);
});

test("kafka_schemas.schemas.subjects.check_kafka_compatibility", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"is_compatible":false,"messages":["sample"]}',
  });
  await client.kafkaSchemas.schemas.subjects.checkKafkaCompatibility(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "subject",
    CheckKafkaSchemaCompatibilityRequestSerializer.parse(
      parseJson('{"schema":"sample","schema_type":"protobuf"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/compatibility-check",
  ]);
});

test("kafka_schemas.schemas.subjects.list_versions", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"versions":[-2147483648]}',
  });
  await client.kafkaSchemas.schemas.subjects.listVersions(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "subject"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions",
  ]);
});

test("kafka_schemas.schemas.subjects.create_version", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"id":-2147483648}',
  });
  await client.kafkaSchemas.schemas.subjects.createVersion(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "subject",
    RegisterKafkaSchemaRequestSerializer.parse(
      parseJson('{"schema":"sample","schema_type":"protobuf"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions",
  ]);
});

test("kafka_schemas.schemas.subjects.retrieve_version", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"id":-2147483648,"references":[{"name":"sample","subject":"sample","version":-123456789}],"schema":"sample","schema_type":"protobuf","subject":"sample","version":2147483647}',
  });
  await client.kafkaSchemas.schemas.subjects.retrieveVersion(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "subject",
    "version"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions/version",
  ]);
});
