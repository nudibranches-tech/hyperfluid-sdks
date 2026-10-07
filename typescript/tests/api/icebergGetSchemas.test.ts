// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("iceberg_get_schemas.list_data_container_iceberg_schemas", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"cdc_enabled":true,"created_at":"2023-12-31T23:59:59.999-05:30","creator_id":"3fa85f64-5717-4562-b3fc-2c963f66afa6","data_container_id":"00000000-0000-0000-0000-000000000000","id":"00000000-0000-0000-0000-000000000000","location":"sample","medallion_tier":"sample","schema_name":"sample","updated_at":"2023-12-31T23:59:59.999-05:30"}]',
  });
  await client.icebergGetSchemas.listDataContainerIcebergSchemas(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas",
  ]);
});
