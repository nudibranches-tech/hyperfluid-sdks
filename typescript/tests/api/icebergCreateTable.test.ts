// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import {
  parseJson,
  CreateIcebergTableMetadataRequestSerializer,
} from "../../src/index.js";
import { mock } from "./mock.js";

test("iceberg_create_table.create_data_container_iceberg_table", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '{"created_at":"2023-12-31T23:59:59.999-05:30","creator_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","ddl_statement":"sample","id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","schema_id":"00000000-0000-0000-0000-000000000000","table_name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}',
  });
  await client.icebergCreateTable.createDataContainerIcebergTable(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    CreateIcebergTableMetadataRequestSerializer.parse(
      parseJson(
        '{"description":"sample","schema_id":"00000000-0000-0000-0000-000000000000","table_name":"sample"}'
      )
    )
  );
  assert.deepEqual(requests, [
    "POST /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/tables",
  ]);
});
