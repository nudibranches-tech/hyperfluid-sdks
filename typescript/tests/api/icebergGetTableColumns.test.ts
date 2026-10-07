// this file is @generated
import assert from "node:assert/strict";
import { test } from "node:test";
import { mock } from "./mock.js";

test("iceberg_get_table_columns.list_data_container_iceberg_schema_table_columns", async () => {
  const { client, requests } = mock({
    status: 200,
    contentType: "application/json",
    body: '[{"data_type":"sample","name":"sample","nullable":true}]',
  });
  await client.icebergGetTableColumns.listDataContainerIcebergSchemaTableColumns(
    "3fa85f64-5717-4562-b3fc-2c963f66afa6",
    "schema_name",
    "table_name"
  );
  assert.deepEqual(requests, [
    "GET /api/v1/data-containers/iceberg/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/schema_name/tables/table_name/columns",
  ]);
});
