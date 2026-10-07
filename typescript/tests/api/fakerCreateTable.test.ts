// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { parseJson, CreateFakerTableRequestSerializer } from "../../src/index.js";
import { mock } from "./mock.js";

test("faker_create_table.create_data_container_faker_schema_table", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","data_container_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","fields":[{"field_type":"sample","name":"sample"}],"id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.fakerCreateTable.createDataContainerFakerSchemaTable(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateFakerTableRequestSerializer.parse(
      parseJson('{"name":"sample","sql_request":"sample"}')
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables",
  ]);
});
