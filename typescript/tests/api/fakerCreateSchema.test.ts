// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CreateFakerSchemaRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("faker_create_schema.create_data_container_faker_schema", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","id":"00000000-0000-0000-0000-000000000000","name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.fakerCreateSchema.createDataContainerFakerSchema(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateFakerSchemaRequestSerializer.parse(
      parseJson('{"description":"sample","name":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas",
  ]);
});
